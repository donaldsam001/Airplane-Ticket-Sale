'use client';

import { useEffect, useState } from 'react';
import { useParams, useRouter } from 'next/navigation';
import Link from 'next/link';
import apiClient from '@/lib/api-client';
import { Booking } from '@/types';
import { formatDate, formatTime, formatCurrency } from '@/lib/utils';

export default function ConfirmationPage() {
  const params = useParams();
  const router = useRouter();
  const bookingId = params.bookingId as string;

  const [booking, setBooking] = useState<Booking | null>(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchBooking = async () => {
      try {
        const response = await apiClient.get(`/bookings/${bookingId}`);
        setBooking(response.data);
      } catch (error) {
        console.error('Failed to fetch booking:', error);
        router.push('/dashboard');
      } finally {
        setLoading(false);
      }
    };

    fetchBooking();
  }, [bookingId, router]);

  if (loading) {
    return <div className="text-center py-12">Loading confirmation...</div>;
  }

  if (!booking) {
    return <div className="text-center py-12">Booking not found</div>;
  }

  return (
    <div className="max-w-2xl mx-auto">
      {/* Success Message */}
      <div className="card text-center mb-8">
        <div className="text-6xl mb-4">✓</div>
        <h1 className="text-3xl font-bold text-foreground mb-2">Booking Confirmed!</h1>
        <p className="text-muted-foreground mb-4">
          Your flight has been booked successfully. A confirmation email has been sent to your inbox.
        </p>
        <div className="inline-block px-4 py-2 bg-accent/10 rounded-lg">
          <p className="text-sm text-muted-foreground">Booking Number</p>
          <p className="text-2xl font-bold text-accent">{booking.bookingNumber}</p>
        </div>
      </div>

      {/* Booking Details */}
      <div className="card mb-8">
        <h2 className="text-2xl font-bold text-foreground mb-6">Booking Details</h2>

        {/* Flight Info */}
        <div className="mb-6 pb-6 border-b border-border">
          <div className="flex justify-between items-start mb-4">
            <div>
              <p className="text-muted-foreground text-sm">Departure</p>
              <p className="text-2xl font-bold text-foreground">
                {formatTime(booking.flight.departureTime)}
              </p>
              <p className="text-foreground font-semibold mt-1">
                {booking.flight.departureAirport.code}
              </p>
            </div>
            <div className="text-right">
              <p className="text-muted-foreground text-sm">Arrival</p>
              <p className="text-2xl font-bold text-foreground">
                {formatTime(booking.flight.arrivalTime)}
              </p>
              <p className="text-foreground font-semibold mt-1">
                {booking.flight.arrivalAirport.code}
              </p>
            </div>
          </div>

          <div className="grid grid-cols-2 gap-4 text-sm">
            <div>
              <p className="text-muted-foreground">Flight</p>
              <p className="text-foreground font-semibold">{booking.flight.flightNumber}</p>
            </div>
            <div>
              <p className="text-muted-foreground">Date</p>
              <p className="text-foreground font-semibold">
                {formatDate(booking.flight.departureTime)}
              </p>
            </div>
            <div>
              <p className="text-muted-foreground">Airline</p>
              <p className="text-foreground font-semibold">{booking.flight.airline.name}</p>
            </div>
            <div>
              <p className="text-muted-foreground">Aircraft</p>
              <p className="text-foreground font-semibold">{booking.flight.aircraft.model}</p>
            </div>
          </div>
        </div>

        {/* Passengers */}
        <div className="mb-6">
          <h3 className="font-semibold text-foreground mb-3">Passengers</h3>
          <div className="space-y-2">
            {booking.passengers.map((passenger, idx) => (
              <div key={idx} className="flex justify-between p-3 bg-secondary rounded border border-border">
                <span className="text-foreground">
                  {passenger.firstName} {passenger.lastName}
                </span>
                <span className="text-muted-foreground text-sm">
                  Seat {booking.tickets[idx]?.seatNumber || 'TBD'}
                </span>
              </div>
            ))}
          </div>
        </div>

        {/* Total Cost */}
        <div className="pt-6 border-t border-border">
          <div className="flex justify-between items-center text-lg">
            <span className="font-bold text-foreground">Total Cost</span>
            <span className="text-2xl font-bold text-accent">
              {formatCurrency(booking.totalPrice)}
            </span>
          </div>
        </div>
      </div>

      {/* Next Steps */}
      <div className="card mb-8">
        <h3 className="text-lg font-bold text-foreground mb-4">What's Next?</h3>
        <ul className="space-y-3 text-foreground">
          <li className="flex gap-3">
            <span className="text-accent font-bold">1.</span>
            <span>Check your email for booking confirmation and e-ticket</span>
          </li>
          <li className="flex gap-3">
            <span className="text-accent font-bold">2.</span>
            <span>Arrive at the airport 2-3 hours before departure</span>
          </li>
          <li className="flex gap-3">
            <span className="text-accent font-bold">3.</span>
            <span>Present your e-ticket and passport at check-in</span>
          </li>
          <li className="flex gap-3">
            <span className="text-accent font-bold">4.</span>
            <span>Have a great trip!</span>
          </li>
        </ul>
      </div>

      {/* Actions */}
      <div className="flex gap-4">
        <Link href="/my-bookings" className="flex-1 btn-primary text-center">
          View My Bookings
        </Link>
        <Link href="/search" className="flex-1 btn-secondary text-center">
          Search More Flights
        </Link>
      </div>
    </div>
  );
}
