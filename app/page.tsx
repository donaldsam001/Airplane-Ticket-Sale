'use client';

import Link from 'next/link';

export default function Home() {
  return (
    <main className="min-h-screen bg-gradient-to-b from-slate-900 to-slate-800">
      {/* Header */}
      <header className="border-b border-border bg-secondary">
        <div className="max-w-7xl mx-auto px-6 py-4 flex justify-between items-center">
          <div className="text-2xl font-bold text-accent">SkyBook</div>
          <nav className="flex gap-6">
            <Link href="/auth/login" className="text-foreground hover:text-accent transition">
              Login
            </Link>
            <Link href="/auth/register" className="text-foreground hover:text-accent transition">
              Register
            </Link>
          </nav>
        </div>
      </header>

      {/* Hero Section */}
      <section className="max-w-7xl mx-auto px-6 py-20">
        <div className="text-center">
          <h1 className="text-5xl font-bold text-foreground mb-6">
            Book Your Flights with Ease
          </h1>
          <p className="text-xl text-muted-foreground mb-12 max-w-2xl mx-auto">
            Discover the best flight deals, manage your bookings, and travel with confidence. SkyBook makes flight booking simple and seamless.
          </p>
          <div className="flex gap-4 justify-center">
            <Link href="/auth/login" className="btn-primary">
              Get Started
            </Link>
            <Link href="/auth/register" className="btn-secondary">
              Create Account
            </Link>
          </div>
        </div>
      </section>

      {/* Features Section */}
      <section className="bg-secondary border-y border-border py-16">
        <div className="max-w-7xl mx-auto px-6">
          <h2 className="text-3xl font-bold text-center mb-12">Why Choose SkyBook?</h2>
          <div className="grid grid-cols-1 md:grid-cols-3 gap-8">
            {[
              {
                title: 'Best Prices',
                description: 'Compare and find the best flight deals in seconds'
              },
              {
                title: 'Easy Booking',
                description: 'Simple and intuitive booking process with multiple options'
              },
              {
                title: 'Secure Payments',
                description: 'Industry-leading security for all your transactions'
              }
            ].map((feature, idx) => (
              <div key={idx} className="card text-center">
                <h3 className="text-xl font-semibold mb-3">{feature.title}</h3>
                <p className="text-muted-foreground">{feature.description}</p>
              </div>
            ))}
          </div>
        </div>
      </section>
    </main>
  );
}
