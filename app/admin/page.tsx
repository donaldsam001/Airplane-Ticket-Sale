'use client';

import { useEffect, useState } from 'react';
import apiClient from '@/lib/api-client';
import Link from 'next/link';

interface DashboardStats {
  totalUsers: number;
  totalBookings: number;
  totalRevenue: number;
  averageBookingValue: number;
  pendingBookings: number;
  confirmedBookings: number;
}

export default function AdminDashboard() {
  const [stats, setStats] = useState<DashboardStats | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchStats = async () => {
      try {
        const response = await apiClient.get('/admin/stats');
        setStats(response.data);
      } catch (error) {
        console.error('Failed to fetch stats:', error);
      } finally {
        setLoading(false);
      }
    };

    fetchStats();
  }, []);

  if (loading) {
    return <div className="text-center py-12">Loading dashboard...</div>;
  }

  const statCards = [
    {
      label: 'Total Users',
      value: stats?.totalUsers ?? 0,
      color: 'text-blue-500',
    },
    {
      label: 'Total Bookings',
      value: stats?.totalBookings ?? 0,
      color: 'text-green-500',
    },
    {
      label: 'Total Revenue',
      value: `$${stats?.totalRevenue ?? 0}`,
      color: 'text-purple-500',
    },
    {
      label: 'Avg Booking Value',
      value: `$${stats?.averageBookingValue ?? 0}`,
      color: 'text-cyan-500',
    },
  ];

  return (
    <div className="space-y-8">
      {/* Header */}
      <div>
        <h1 className="text-3xl font-bold text-foreground mb-2">
          Admin Dashboard
        </h1>
        <p className="text-muted-foreground">
          Manage users, flights, bookings, and view analytics
        </p>
      </div>

      {/* Stats Grid */}
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        {statCards.map((stat, idx) => (
          <div key={idx} className="card">
            <p className="text-muted-foreground text-sm mb-2">{stat.label}</p>
            <p className={`text-3xl font-bold ${stat.color}`}>
              {stat.value}
            </p>
          </div>
        ))}
      </div>

      {/* Booking Status Overview */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        <div className="card">
          <h2 className="text-xl font-bold text-foreground mb-6">Booking Status</h2>
          <div className="space-y-4">
            <div>
              <div className="flex justify-between mb-2">
                <span className="text-foreground">Confirmed</span>
                <span className="font-semibold text-accent">{stats?.confirmedBookings ?? 0}</span>
              </div>
              <div className="w-full bg-border rounded-full h-2">
                <div
                  className="bg-success h-2 rounded-full"
                  style={{ width: `${((stats?.confirmedBookings ?? 0) / (stats?.totalBookings ?? 1)) * 100}%` }}
                ></div>
              </div>
            </div>
            <div>
              <div className="flex justify-between mb-2">
                <span className="text-foreground">Pending</span>
                <span className="font-semibold text-accent">{stats?.pendingBookings ?? 0}</span>
              </div>
              <div className="w-full bg-border rounded-full h-2">
                <div
                  className="bg-yellow-500 h-2 rounded-full"
                  style={{ width: `${((stats?.pendingBookings ?? 0) / (stats?.totalBookings ?? 1)) * 100}%` }}
                ></div>
              </div>
            </div>
          </div>
        </div>

        {/* Quick Actions */}
        <div className="card">
          <h2 className="text-xl font-bold text-foreground mb-6">Quick Actions</h2>
          <div className="space-y-3">
            <Link
              href="/admin/users"
              className="block p-4 border border-border rounded-lg hover:border-accent hover:bg-secondary/50 transition"
            >
              <p className="font-semibold text-foreground">Manage Users</p>
              <p className="text-sm text-muted-foreground">View and edit user accounts</p>
            </Link>
            <Link
              href="/admin/flights"
              className="block p-4 border border-border rounded-lg hover:border-accent hover:bg-secondary/50 transition"
            >
              <p className="font-semibold text-foreground">Manage Flights</p>
              <p className="text-sm text-muted-foreground">Add, edit, or remove flights</p>
            </Link>
            <Link
              href="/admin/bookings"
              className="block p-4 border border-border rounded-lg hover:border-accent hover:bg-secondary/50 transition"
            >
              <p className="font-semibold text-foreground">View Bookings</p>
              <p className="text-sm text-muted-foreground">Monitor all booking activity</p>
            </Link>
            <Link
              href="/admin/analytics"
              className="block p-4 border border-border rounded-lg hover:border-accent hover:bg-secondary/50 transition"
            >
              <p className="font-semibold text-foreground">Analytics</p>
              <p className="text-sm text-muted-foreground">View detailed reports and trends</p>
            </Link>
          </div>
        </div>
      </div>
    </div>
  );
}
