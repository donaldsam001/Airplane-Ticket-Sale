'use client';

import Link from 'next/link';
import { useAuthStore } from '@/store/auth-store';

export default function DashboardPage() {
  const user = useAuthStore((state) => state.user);

  return (
    <div>
      <div className="mb-8">
        <h1 className="text-3xl font-bold text-foreground mb-2">
          Welcome, {user?.firstName}!
        </h1>
        <p className="text-muted-foreground">
          Ready for your next adventure? Start by searching for flights.
        </p>
      </div>

      {/* Quick Actions */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6 mb-12">
        <Link href="/search" className="card hover:border-accent transition cursor-pointer group">
          <div className="flex items-start justify-between">
            <div>
              <h3 className="text-xl font-semibold text-foreground group-hover:text-accent transition">
                Search Flights
              </h3>
              <p className="text-muted-foreground mt-2">
                Find and book your next flight
              </p>
            </div>
            <div className="text-2xl">✈️</div>
          </div>
        </Link>

        <Link href="/my-bookings" className="card hover:border-accent transition cursor-pointer group">
          <div className="flex items-start justify-between">
            <div>
              <h3 className="text-xl font-semibold text-foreground group-hover:text-accent transition">
                My Bookings
              </h3>
              <p className="text-muted-foreground mt-2">
                View and manage your reservations
              </p>
            </div>
            <div className="text-2xl">📋</div>
          </div>
        </Link>

        <div className="card">
          <div className="flex items-start justify-between">
            <div>
              <h3 className="text-xl font-semibold text-foreground">Account Settings</h3>
              <p className="text-muted-foreground mt-2">
                Update your profile information
              </p>
            </div>
            <div className="text-2xl">⚙️</div>
          </div>
        </div>
      </div>

      {/* Recent Activity */}
      <div className="card">
        <h2 className="text-2xl font-bold text-foreground mb-6">Recent Bookings</h2>
        <div className="text-center py-12">
          <p className="text-muted-foreground">No bookings yet. Start by searching for flights!</p>
        </div>
      </div>
    </div>
  );
}
