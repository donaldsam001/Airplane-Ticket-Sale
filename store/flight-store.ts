import { create } from 'zustand';
import { Flight, FlightSearchParams } from '@/types';
import apiClient from '@/lib/api-client';

interface FlightStore {
  flights: Flight[];
  selectedFlight: Flight | null;
  loading: boolean;
  searchFlights: (params: FlightSearchParams) => Promise<void>;
  selectFlight: (flight: Flight) => void;
  clearSearch: () => void;
}

export const useFlightStore = create<FlightStore>((set) => ({
  flights: [],
  selectedFlight: null,
  loading: false,

  searchFlights: async (params: FlightSearchParams) => {
    set({ loading: true });
    try {
      const response = await apiClient.get('/flights/search', { params });
      set({ flights: response.data, loading: false });
    } catch (error) {
      console.error('Flight search failed:', error);
      set({ loading: false });
      throw error;
    }
  },

  selectFlight: (flight) => set({ selectedFlight: flight }),

  clearSearch: () => set({ flights: [], selectedFlight: null }),
}));
