'use client';

import { useEffect, useState } from 'react';
import apiClient from '@/lib/api-client';

interface AnalyticsData {
  dailyRevenue: Array<{ date: string; revenue: number }>;
  bookingsByAirline: Array<{ airline: string; count: number }>;
  topRoutes: Array<{ route: string; bookings: number }>;
  monthlyGrowth: Array<{ month: string; bookings: number }>;
}

export default function AdminAnalyticsPage() {
  const [analytics, setAnalytics] = useState<AnalyticsData | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchAnalytics = async () => {
      try {
        const response = await apiClient.get('/admin/analytics');
        setAnalytics(response.data);
      } catch (error) {
        console.error('Failed to fetch analytics:', error);
      } finally {
        setLoading(false);
      }
    };

    fetchAnalytics();
  }, []);

  if (loading) {
    return <div className="text-center py-12">Loading analytics...</div>;
  }

  return (
    <div className="space-y-8">
      {/* Header */}
      <div>
        <h1 className="text-3xl font-bold text-foreground mb-2">Analytics</h1>
        <p className="text-muted-foreground">View detailed reports and trends</p>
      </div>

      {/* Charts Grid */}
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
        {/* Daily Revenue Chart */}
        <div className="card">
          <h2 className="text-xl font-bold text-foreground mb-6">Daily Revenue</h2>
          <div className="h-64 flex items-end gap-2 bg-secondary rounded p-4">
            {analytics?.dailyRevenue.slice(-7).map((item, idx) => {
              const maxRevenue = Math.max(...analytics.dailyRevenue.map(r => r.revenue));
              const height = (item.revenue / maxRevenue) * 100;
              return (
                <div key={idx} className="flex-1 flex flex-col items-center">
                  <div
                    className="w-full bg-accent rounded-t"
                    style={{ height: `${height}%`, minHeight: '4px' }}
                  ></div>
                  <span className="text-xs text-muted-foreground mt-2">
                    {new Date(item.date).getDate()}
                  </span>
                </div>
              );
            })}
          </div>
        </div>

        {/* Bookings by Airline */}
        <div className="card">
          <h2 className="text-xl font-bold text-foreground mb-6">Bookings by Airline</h2>
          <div className="space-y-4">
            {analytics?.bookingsByAirline.map((item, idx) => (
              <div key={idx}>
                <div className="flex justify-between mb-2">
                  <span className="text-foreground">{item.airline}</span>
                  <span className="font-semibold text-accent">{item.count}</span>
                </div>
                <div className="w-full bg-border rounded-full h-2">
                  <div
                    className="bg-accent h-2 rounded-full"
                    style={{
                      width: `${
                        (item.count /
                          Math.max(...(analytics?.bookingsByAirline.map(b => b.count) || [1]))) *
                        100
                      }%`,
                    }}
                  ></div>
                </div>
              </div>
            ))}
          </div>
        </div>

        {/* Top Routes */}
        <div className="card">
          <h2 className="text-xl font-bold text-foreground mb-6">Top Routes</h2>
          <div className="space-y-3">
            {analytics?.topRoutes.map((item, idx) => (
              <div key={idx} className="flex justify-between items-center p-3 bg-secondary rounded border border-border">
                <span className="text-foreground font-semibold">{item.route}</span>
                <span className="text-accent">{item.bookings} bookings</span>
              </div>
            ))}
          </div>
        </div>

        {/* Monthly Growth */}
        <div className="card">
          <h2 className="text-xl font-bold text-foreground mb-6">Monthly Booking Growth</h2>
          <div className="space-y-4">
            {analytics?.monthlyGrowth.map((item, idx) => (
              <div key={idx}>
                <div className="flex justify-between mb-2">
                  <span className="text-foreground">{item.month}</span>
                  <span className="font-semibold text-accent">{item.bookings}</span>
                </div>
                <div className="w-full bg-border rounded-full h-2">
                  <div
                    className="bg-success h-2 rounded-full"
                    style={{
                      width: `${
                        (item.bookings /
                          Math.max(...(analytics?.monthlyGrowth.map(m => m.bookings) || [1]))) *
                        100
                      }%`,
                    }}
                  ></div>
                </div>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
}
