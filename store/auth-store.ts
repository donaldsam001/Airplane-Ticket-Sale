import { create } from 'zustand';
import { persist } from 'zustand/middleware';
import Cookie from 'js-cookie';
import { User, AuthState } from '@/types';
import apiClient from '@/lib/api-client';

interface AuthStore extends AuthState {
  setUser: (user: User | null) => void;
  setToken: (token: string | null) => void;
  login: (email: string, password: string) => Promise<void>;
  register: (data: any) => Promise<void>;
  logout: () => void;
  checkAuth: () => Promise<void>;
}

export const useAuthStore = create<AuthStore>()(
  persist(
    (set, get) => ({
      user: null,
      token: null,
      isAuthenticated: false,

      setUser: (user) => set({ user, isAuthenticated: !!user }),
      setToken: (token) => set({ token }),

      login: async (email: string, password: string) => {
        try {
          const response = await apiClient.post('/auth/login', { email, password });
          const { token, refreshToken } = response.data;

          Cookie.set('authToken', token, { expires: 7 });
          Cookie.set('refreshToken', refreshToken, { expires: 7 });

          set({ token, isAuthenticated: true });

          // Fetch user info
          const userResponse = await apiClient.get('/users/me');
          set({ user: userResponse.data });
        } catch (error) {
          console.error('Login failed:', error);
          throw error;
        }
      },

      register: async (data) => {
        try {
          const response = await apiClient.post('/auth/register', data);
          const { token, refreshToken } = response.data;

          Cookie.set('authToken', token, { expires: 7 });
          Cookie.set('refreshToken', refreshToken, { expires: 7 });

          set({ token, isAuthenticated: true });

          // Fetch user info
          const userResponse = await apiClient.get('/users/me');
          set({ user: userResponse.data });
        } catch (error) {
          console.error('Registration failed:', error);
          throw error;
        }
      },

      logout: () => {
        Cookie.remove('authToken');
        Cookie.remove('refreshToken');
        set({ user: null, token: null, isAuthenticated: false });
      },

      checkAuth: async () => {
        const token = Cookie.get('authToken');
        if (token) {
          try {
            const response = await apiClient.get('/users/me');
            set({ user: response.data, token, isAuthenticated: true });
          } catch (error) {
            Cookie.remove('authToken');
            Cookie.remove('refreshToken');
            set({ user: null, token: null, isAuthenticated: false });
          }
        }
      },
    }),
    {
      name: 'auth-store',
      partialize: (state) => ({
        user: state.user,
        isAuthenticated: state.isAuthenticated,
      }),
    }
  )
);
