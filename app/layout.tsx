import type { Metadata } from 'next';
import './globals.css';

export const metadata: Metadata = {
  title: 'SkyBook - Flight Ticket Booking System',
  description: 'Book your flights easily and manage your bookings with SkyBook',
};

export default function RootLayout({
  children,
}: {
  children: React.ReactNode
}) {
  return (
    <html lang="en">
      <body suppressHydrationWarning>
        {children}
      </body>
    </html>
  );
}
