'use client';

import { Flight } from '@/types';
import FlightCard from './FlightCard';

interface FlightResultsListProps {
  flights: Flight[];
  onSelect: (flightId: number) => void;
}

export default function FlightResultsList({ flights, onSelect }: FlightResultsListProps) {
  return (
    <div className="space-y-4">
      <h3 className="text-lg font-semibold text-foreground">
        Found {flights.length} flight{flights.length !== 1 ? 's' : ''}
      </h3>
      <div className="space-y-4">
        {flights.map((flight) => (
          <FlightCard key={flight.id} flight={flight} onSelect={onSelect} />
        ))}
      </div>
    </div>
  );
}
