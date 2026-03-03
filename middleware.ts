import { NextRequest, NextResponse } from 'next/server';

const publicPaths = ['/', '/auth/login', '/auth/register'];
const customerPaths = ['/search', '/booking', '/my-bookings'];
const agentPaths = ['/agent'];
const managementPaths = ['/management'];
const adminPaths = ['/admin'];

export function middleware(request: NextRequest) {
  const token = request.cookies.get('authToken')?.value;
  const { pathname } = request.nextUrl;

  // Allow public paths
  if (publicPaths.includes(pathname)) {
    return NextResponse.next();
  }

  // Redirect to login if no token
  if (!token && !publicPaths.includes(pathname)) {
    return NextResponse.redirect(new URL('/auth/login', request.url));
  }

  // For now, allow access if token exists. In production, verify token and check roles
  return NextResponse.next();
}

export const config = {
  matcher: ['/((?!_next/static|_next/image|favicon.ico).*)'],
};
