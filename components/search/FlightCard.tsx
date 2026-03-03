'use client';

import { Flight } from '@/types';
import { formatTime, formatDuration } from '@/lib/utils';

interface FlightCardProps {
  flight: Flight;
  onSelect: (flightId: number) => void;
}

export default function FlightCard({ flight, onSelect }: FlightCardProps) {
  const departureTime = formatTime(flight.departureTime);
  const arrivalTime = formatTime(flight.arrivalTime);
  const duration = formatDuration(flight.duration);

  return (
    <div className="card hover:border-accent transition cursor-pointer" onClick={() => onSelect(flight.id)}>
      <div className="flex justify-between items-start mb-4">
        <div>
          <div className="flex items-center gap-3 mb-2">
            {flight.airline.logo && (
              <img src={flight.airline.logo} alt={flight.airline.name} className="w-8 h-8" />
            )}
            <span className="font-semibold text-foreground">{flight.airline.name}</span>
            <span className="text-muted-foreground text-sm">{flight.flightNumber}</span>
          </div>
        </div>
        <div className="text-right">
          <div className="text-sm text-muted-foreground">Status</div>
          <div className="font-semibold text-foreground">{flight.status}</div>
        </div>
      </div>

      <div className="grid grid-cols-3 gap-4 mb-6 py-4 border-y border-border">
        <div className="text-center">
          <div className="text-2xl font-bold text-foreground">{departureTime}</div>
          <div className="text-sm text-muted-foreground">{flight.departureAirport.code}</div>
          <div className="text-xs text-muted-foreground">{flight.departureAirport.city}</div>
        </div>

        <div className="flex flex-col items-center justify-center">
          <div className="text-xs text-muted-foreground mb-2">{duration}</div>
          <div className="flex items-center gap-2 w-full">
            <div className="h-px flex-1 bg-border"></div>
            <div className="text-xs text-muted-foreground">✈</div>
            <div className="h-px flex-1 bg-border"></div>
          </div>
        </div>

        <div className="text-center">
          <div className="text-2xl font-bold text-foreground">{arrivalTime}</div>
          <div className="text-sm text-muted-foreground">{flight.arrivalAirport.code}</div>
          <div className="text-xs text-muted-foreground">{flight.arrivalAirport.city}</div>
        </div>
      </div>

      <div className="flex justify-between items-center">
        <div className="space-y-2">
          <div>
            <span className="text-sm text-muted-foreground">Economy: </span>
            <span className="font-semibold text-foreground">${flight.economyPrice}</span>
            <span className="text-xs text-muted-foreground ml-2">({flight.availableEconomySeats} seats)</span>
          </div>
          <div>
            <span className="text-sm text-muted-foreground">Business: </span>
            <span className="font-semibold text-foreground">${flight.businessPrice}</span>
            <span className="text-xs text-muted-foreground ml-2">({flight.availableBusinessSeats} seats)</span>
          </div>
        </div>
        <button
          onClick={(e) => {
            e.stopPropagation();
            onSelect(flight.id);
          }}
          className="btn-primary"
        >
          Book Now
        </button>
      </div>
    </div>
  );
}
