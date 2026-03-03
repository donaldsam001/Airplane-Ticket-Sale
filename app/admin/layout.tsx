'use client';

import { useEffect } from 'react';
import { useRouter } from 'next/navigation';
import { useAuthStore } from '@/store/auth-store';
import Link from 'next/link';

export default function AdminLayout({
  children,
}: {
  children: React.ReactNode;
}) {
  const router = useRouter();
  const { user, isAuthenticated, logout, checkAuth } = useAuthStore();

  useEffect(() => {
    checkAuth();
  }, [checkAuth]);

  useEffect(() => {
    if (!isAuthenticated || user?.role?.roleName !== 'ADMIN') {
      router.push('/dashboard');
    }
  }, [isAuthenticated, user, router]);

  const handleLogout = () => {
    logout();
    router.push('/auth/login');
  };

  if (!isAuthenticated || !user || user.role.roleName !== 'ADMIN') {
    return <div className="min-h-screen bg-background flex items-center justify-center">Loading...</div>;
  }

  return (
    <div className="min-h-screen bg-background">
      {/* Header */}
      <header className="border-b border-border bg-secondary sticky top-0 z-50">
        <div className="max-w-7xl mx-auto px-6 py-4 flex justify-between items-center">
          <Link href="/admin" className="text-2xl font-bold text-accent">
            SkyBook Admin
          </Link>
          <div className="flex items-center gap-8">
            <nav className="flex items-center gap-6">
              <Link href="/admin" className="text-foreground hover:text-accent transition">
                Dashboard
              </Link>
              <Link href="/admin/users" className="text-foreground hover:text-accent transition">
                Users
              </Link>
              <Link href="/admin/flights" className="text-foreground hover:text-accent transition">
                Flights
              </Link>
              <Link href="/admin/bookings" className="text-foreground hover:text-accent transition">
                Bookings
              </Link>
              <Link href="/admin/analytics" className="text-foreground hover:text-accent transition">
                Analytics
              </Link>
            </nav>
            <div className="flex items-center gap-4">
              <span className="text-sm text-muted-foreground">
                {user.firstName} {user.lastName}
              </span>
              <button
                onClick={handleLogout}
                className="px-4 py-2 rounded-lg text-foreground hover:bg-primary hover:text-primary-foreground transition"
              >
                Logout
              </button>
            </div>
          </div>
        </div>
      </header>

      {/* Main Content */}
      <main className="max-w-7xl mx-auto px-6 py-8">
        {children}
      </main>
    </div>
  );
}
