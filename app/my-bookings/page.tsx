'use client';

import { useEffect, useState } from 'react';
import apiClient from '@/lib/api-client';
import { Booking } from '@/types';
import { formatDate, formatTime } from '@/lib/utils';

export default function MyBookingsPage() {
  const [bookings, setBookings] = useState<Booking[]>([]);
  const [loading, setLoading] = useState(true);
  const [filter, setFilter] = useState<'all' | 'upcoming' | 'past'>('all');

  useEffect(() => {
    const fetchBookings = async () => {
      try {
        const response = await apiClient.get('/bookings/my-bookings');
        setBookings(response.data);
      } catch (error) {
        console.error('Failed to fetch bookings:', error);
      } finally {
        setLoading(false);
      }
    };

    fetchBookings();
  }, []);

  const filteredBookings = bookings.filter((booking) => {
    const flightDate = new Date(booking.flight.departureTime);
    const today = new Date();

    if (filter === 'upcoming') {
      return flightDate > today;
    } else if (filter === 'past') {
      return flightDate <= today;
    }
    return true;
  });

  return (
    <div className="space-y-8">
      <div>
        <h1 className="text-3xl font-bold text-foreground mb-2">My Bookings</h1>
        <p className="text-muted-foreground">View and manage all your flight bookings</p>
      </div>

      {/* Filter Tabs */}
      <div className="flex gap-4">
        {['all', 'upcoming', 'past'].map((f) => (
          <button
            key={f}
            onClick={() => setFilter(f as any)}
            className={`px-4 py-2 rounded-lg font-medium transition ${
              filter === f
                ? 'bg-accent text-accent-foreground'
                : 'bg-secondary text-foreground hover:border-accent'
            }`}
          >
            {f.charAt(0).toUpperCase() + f.slice(1)} Bookings
          </button>
        ))}
      </div>

      {/* Bookings List */}
      {loading ? (
        <div className="card text-center py-12">
          <p className="text-muted-foreground">Loading bookings...</p>
        </div>
      ) : filteredBookings.length === 0 ? (
        <div className="card text-center py-12">
          <p className="text-muted-foreground">No {filter !== 'all' ? filter : ''} bookings found</p>
        </div>
      ) : (
        <div className="space-y-4">
          {filteredBookings.map((booking) => (
            <div key={booking.id} className="card hover:border-accent transition">
              <div className="flex justify-between items-start mb-4 pb-4 border-b border-border">
                <div>
                  <h3 className="text-lg font-bold text-foreground">
                    {booking.flight.flightNumber}
                  </h3>
                  <p className="text-muted-foreground text-sm">
                    Booking: {booking.bookingNumber}
                  </p>
                </div>
                <div className="text-right">
                  <div className={`px-3 py-1 rounded-full text-sm font-semibold ${
                    booking.status === 'CONFIRMED'
                      ? 'bg-success/10 text-success'
                      : booking.status === 'PENDING'
                      ? 'bg-yellow-500/10 text-yellow-500'
                      : 'bg-error/10 text-error'
                  }`}>
                    {booking.status}
                  </div>
                </div>
              </div>

              <div className="grid grid-cols-1 md:grid-cols-3 gap-4 mb-4">
                <div>
                  <p className="text-muted-foreground text-sm">Departure</p>
                  <p className="text-foreground font-semibold">
                    {formatTime(booking.flight.departureTime)}
                  </p>
                  <p className="text-sm text-foreground">{booking.flight.departureAirport.code}</p>
                </div>
                <div>
                  <p className="text-muted-foreground text-sm">Arrival</p>
                  <p className="text-foreground font-semibold">
                    {formatTime(booking.flight.arrivalTime)}
                  </p>
                  <p className="text-sm text-foreground">{booking.flight.arrivalAirport.code}</p>
                </div>
                <div>
                  <p className="text-muted-foreground text-sm">Date</p>
                  <p className="text-foreground font-semibold">
                    {formatDate(booking.flight.departureTime)}
                  </p>
                  <p className="text-sm text-foreground">{booking.passengers.length} passenger{booking.passengers.length !== 1 ? 's' : ''}</p>
                </div>
              </div>

              <div className="flex justify-between items-center pt-4 border-t border-border">
                <p className="text-foreground font-semibold">
                  {booking.flight.airline.name}
                </p>
                <button className="text-accent hover:text-blue-400 font-medium">
                  View Details
                </button>
              </div>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}
