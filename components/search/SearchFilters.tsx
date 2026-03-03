'use client';

import { useState } from 'react';
import { FlightSearchParams } from '@/types';

interface SearchFiltersProps {
  onSearch: (params: FlightSearchParams) => void;
}

export default function SearchFilters({ onSearch }: SearchFiltersProps) {
  const [tripType, setTripType] = useState<'oneway' | 'roundtrip'>('oneway');
  const [departureAirportId, setDepartureAirportId] = useState('');
  const [arrivalAirportId, setArrivalAirportId] = useState('');
  const [departureDate, setDepartureDate] = useState('');
  const [returnDate, setReturnDate] = useState('');
  const [passengers, setPassengers] = useState(1);
  const [cabinClass, setCabinClass] = useState<'ECONOMY' | 'BUSINESS'>('ECONOMY');

  const handleSearch = (e: React.FormEvent) => {
    e.preventDefault();

    if (!departureAirportId || !arrivalAirportId || !departureDate) {
      alert('Please fill in all required fields');
      return;
    }

    onSearch({
      departureAirportId: parseInt(departureAirportId),
      arrivalAirportId: parseInt(arrivalAirportId),
      departureDate,
      returnDate: tripType === 'roundtrip' ? returnDate : undefined,
      passengers,
      cabinClass,
    });
  };

  return (
    <div className="card">
      <h2 className="text-xl font-semibold text-foreground mb-6">Flight Search</h2>

      <form onSubmit={handleSearch} className="space-y-4">
        {/* Trip Type */}
        <div>
          <label className="block text-sm font-medium text-foreground mb-3">Trip Type</label>
          <div className="flex gap-4">
            <label className="flex items-center gap-2 cursor-pointer">
              <input
                type="radio"
                value="oneway"
                checked={tripType === 'oneway'}
                onChange={(e) => setTripType(e.target.value as any)}
                className="w-4 h-4"
              />
              <span className="text-foreground">One Way</span>
            </label>
            <label className="flex items-center gap-2 cursor-pointer">
              <input
                type="radio"
                value="roundtrip"
                checked={tripType === 'roundtrip'}
                onChange={(e) => setTripType(e.target.value as any)}
                className="w-4 h-4"
              />
              <span className="text-foreground">Round Trip</span>
            </label>
          </div>
        </div>

        {/* Departure Airport */}
        <div>
          <label className="block text-sm font-medium text-foreground mb-2">
            From Airport <span className="text-error">*</span>
          </label>
          <input
            type="text"
            className="input"
            placeholder="e.g., JFK, LAX"
            value={departureAirportId}
            onChange={(e) => setDepartureAirportId(e.target.value)}
            required
          />
        </div>

        {/* Arrival Airport */}
        <div>
          <label className="block text-sm font-medium text-foreground mb-2">
            To Airport <span className="text-error">*</span>
          </label>
          <input
            type="text"
            className="input"
            placeholder="e.g., LAX, JFK"
            value={arrivalAirportId}
            onChange={(e) => setArrivalAirportId(e.target.value)}
            required
          />
        </div>

        {/* Departure Date */}
        <div>
          <label className="block text-sm font-medium text-foreground mb-2">
            Departure Date <span className="text-error">*</span>
          </label>
          <input
            type="date"
            className="input"
            value={departureDate}
            onChange={(e) => setDepartureDate(e.target.value)}
            required
          />
        </div>

        {/* Return Date */}
        {tripType === 'roundtrip' && (
          <div>
            <label className="block text-sm font-medium text-foreground mb-2">
              Return Date <span className="text-error">*</span>
            </label>
            <input
              type="date"
              className="input"
              value={returnDate}
              onChange={(e) => setReturnDate(e.target.value)}
              required={tripType === 'roundtrip'}
            />
          </div>
        )}

        {/* Passengers */}
        <div>
          <label className="block text-sm font-medium text-foreground mb-2">Passengers</label>
          <select className="input" value={passengers} onChange={(e) => setPassengers(parseInt(e.target.value))}>
            {[1, 2, 3, 4, 5, 6].map((num) => (
              <option key={num} value={num}>{num} Passenger{num !== 1 ? 's' : ''}</option>
            ))}
          </select>
        </div>

        {/* Cabin Class */}
        <div>
          <label className="block text-sm font-medium text-foreground mb-2">Cabin Class</label>
          <select
            className="input"
            value={cabinClass}
            onChange={(e) => setCabinClass(e.target.value as any)}
          >
            <option value="ECONOMY">Economy</option>
            <option value="BUSINESS">Business</option>
          </select>
        </div>

        {/* Search Button */}
        <button type="submit" className="w-full btn-primary">
          Search Flights
        </button>
      </form>
    </div>
  );
}
