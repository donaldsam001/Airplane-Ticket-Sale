'use client';

import { useState } from 'react';
import { useRouter } from 'next/navigation';
import { useFlightStore } from '@/store/flight-store';
import SearchFilters from '@/components/search/SearchFilters';
import FlightResultsList from '@/components/search/FlightResultsList';

export default function SearchPage() {
  const router = useRouter();
  const { flights, loading, searchFlights } = useFlightStore();
  const [hasSearched, setHasSearched] = useState(false);

  const handleSearch = async (params: any) => {
    try {
      await searchFlights(params);
      setHasSearched(true);
    } catch (error) {
      console.error('Search failed:', error);
    }
  };

  const handleSelectFlight = (flightId: number) => {
    router.push(`/booking/${flightId}`);
  };

  return (
    <div className="space-y-8">
      <div>
        <h1 className="text-3xl font-bold text-foreground mb-2">Search Flights</h1>
        <p className="text-muted-foreground">Find the best flights for your journey</p>
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-4 gap-6">
        {/* Filters Sidebar */}
        <div className="lg:col-span-1">
          <SearchFilters onSearch={handleSearch} />
        </div>

        {/* Results */}
        <div className="lg:col-span-3">
          {loading && (
            <div className="card text-center py-12">
              <p className="text-muted-foreground">Searching for flights...</p>
            </div>
          )}

          {!loading && !hasSearched && (
            <div className="card text-center py-12">
              <p className="text-muted-foreground">Enter your travel details and click search</p>
            </div>
          )}

          {!loading && hasSearched && flights.length === 0 && (
            <div className="card text-center py-12">
              <p className="text-muted-foreground">No flights found. Try different search criteria.</p>
            </div>
          )}

          {!loading && flights.length > 0 && (
            <FlightResultsList flights={flights} onSelect={handleSelectFlight} />
          )}
        </div>
      </div>
    </div>
  );
}
