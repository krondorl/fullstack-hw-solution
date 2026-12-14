import type { Metadata } from "next";
import Link from "next/link";
import "./globals.css";

export const metadata: Metadata = {
  title: {
    default: "Dashboard",
    template: "%s | Dashboard",
  },
};

export default function RootLayout({ children }: LayoutProps<"/">) {
  return (
    <html lang="en">
      <body>
        <h1 className="dashboard-title">
          <Link href="/">IoT Monitoring Dashboard</Link>
        </h1>
        <header>
          <nav className="main-nav" aria-label="Main navigation">
            <Link href="/sensors">Sensors</Link>
            <Link href="/sensor-readings">Sensor Readings</Link>
            <Link href="/alerts">Alerts</Link>
          </nav>
        </header>
        <main>{children}</main>
      </body>
    </html>
  );
}
