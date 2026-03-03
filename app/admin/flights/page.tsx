'use client';

import { useEffect, useState } from 'react';
import apiClient from '@/lib/api-client';
import { Flight, FlightStatus } from '@/types';
import { formatDate, formatTime } from '@/lib/utils';

export default function AdminFlightsPage() {
  const [flights, setFlights] = useState<Flight[]>([]);
  const [loading, setLoading] = useState(true);
  const [showForm, setShowForm] = useState(false);
  const [filter, setFilter] = useState<'all' | 'scheduled' | 'departed' | 'cancelled'>('all');

  useEffect(() => {
    const fetchFlights = async () => {
      try {
        const response = await apiClient.get('/admin/flights');
        setFlights(response.data);
      } catch (error) {
        console.error('Failed to fetch flights:', error);
      } finally {
        setLoading(false);
      }
    };

    fetchFlights();
  }, []);

  const filteredFlights = flights.filter((flight) => {
    if (filter === 'all') return true;
    return flight.status.toLowerCase() === filter.toLowerCase();
  });

  const getStatusColor = (status: FlightStatus) => {
    switch (status) {
      case FlightStatus.SCHEDULED:
        return 'bg-blue-500/10 text-blue-500';
      case FlightStatus.BOARDING:
        return 'bg-yellow-500/10 text-yellow-500';
      case FlightStatus.DEPARTED:
        return 'bg-purple-500/10 text-purple-500';
      case FlightStatus.IN_FLIGHT:
        return 'bg-cyan-500/10 text-cyan-500';
      case FlightStatus.LANDED:
        return 'bg-success/10 text-success';
      case FlightStatus.CANCELLED:
        return 'bg-error/10 text-error';
      default:
        return 'bg-border text-muted-foreground';
    }
  };

  return (
    <div className="space-y-8">
      {/* Header */}
      <div className="flex justify-between items-start">
        <div>
          <h1 className="text-3xl font-bold text-foreground mb-2">Flight Management</h1>
          <p className="text-muted-foreground">Manage flight schedules and details</p>
        </div>
        <button
          onClick={() => setShowForm(!showForm)}
          className="btn-primary"
        >
          {showForm ? 'Cancel' : 'Add New Flight'}
        </button>
      </div>

      {/* Add Flight Form */}
      {showForm && (
        <div className="card">
          <h2 className="text-2xl font-bold text-foreground mb-6">Add New Flight</h2>
          <form className="grid grid-cols-2 gap-4">
            <input type="text" placeholder="Flight Number" className="input" />
            <input type="number" placeholder="Total Seats" className="input" />
            <input type="number" placeholder="Economy Price" className="input" />
            <input type="number" placeholder="Business Price" className="input" />
            <input type="datetime-local" placeholder="Departure Time" className="input" />
            <input type="datetime-local" placeholder="Arrival Time" className="input" />
            <button type="submit" className="col-span-2 btn-primary">
              Create Flight
            </button>
          </form>
        </div>
      )}

      {/* Filters */}
      <div className="flex gap-4">
        {['all', 'scheduled', 'departed', 'cancelled'].map((f) => (
          <button
            key={f}
            onClick={() => setFilter(f as any)}
            className={`px-4 py-2 rounded-lg font-medium transition ${
              filter === f
                ? 'bg-accent text-accent-foreground'
                : 'bg-secondary text-foreground hover:border-accent'
            }`}
          >
            {f.charAt(0).toUpperCase() + f.slice(1)}
          </button>
        ))}
      </div>

      {/* Flights Table */}
      <div className="card overflow-hidden">
        {loading ? (
          <div className="text-center py-12">
            <p className="text-muted-foreground">Loading flights...</p>
          </div>
        ) : filteredFlights.length === 0 ? (
          <div className="text-center py-12">
            <p className="text-muted-foreground">No flights found</p>
          </div>
        ) : (
          <div className="overflow-x-auto">
            <table className="w-full">
              <thead>
                <tr className="border-b border-border">
                  <th className="px-6 py-4 text-left text-sm font-semibold text-foreground">
                    Flight #
                  </th>
                  <th className="px-6 py-4 text-left text-sm font-semibold text-foreground">
                    Route
                  </th>
                  <th className="px-6 py-4 text-left text-sm font-semibold text-foreground">
                    Departure
                  </th>
                  <th className="px-6 py-4 text-left text-sm font-semibold text-foreground">
                    Arrival
                  </th>
                  <th className="px-6 py-4 text-left text-sm font-semibold text-foreground">
                    Seats
                  </th>
                  <th className="px-6 py-4 text-left text-sm font-semibold text-foreground">
                    Status
                  </th>
                  <th className="px-6 py-4 text-left text-sm font-semibold text-foreground">
                    Actions
                  </th>
                </tr>
              </thead>
              <tbody>
                {filteredFlights.map((flight) => (
                  <tr key={flight.id} className="border-b border-border hover:bg-secondary/50">
                    <td className="px-6 py-4 font-semibold text-foreground">
                      {flight.flightNumber}
                    </td>
                    <td className="px-6 py-4 text-foreground">
                      {flight.departureAirport.code} → {flight.arrivalAirport.code}
                    </td>
                    <td className="px-6 py-4 text-muted-foreground text-sm">
                      {formatDate(flight.departureTime)}{' '}
                      {formatTime(flight.departureTime)}
                    </td>
                    <td className="px-6 py-4 text-muted-foreground text-sm">
                      {formatTime(flight.arrivalTime)}
                    </td>
                    <td className="px-6 py-4 text-foreground text-sm">
                      {flight.aircraft.totalSeats} total
                    </td>
                    <td className="px-6 py-4">
                      <span className={`px-3 py-1 rounded-full text-xs font-semibold ${getStatusColor(flight.status)}`}>
                        {flight.status}
                      </span>
                    </td>
                    <td className="px-6 py-4">
                      <div className="flex gap-2">
                        <button className="text-accent hover:text-blue-400 text-sm font-medium">
                          Edit
                        </button>
                        <button className="text-error hover:text-red-400 text-sm font-medium">
                          Delete
                        </button>
                      </div>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
}
