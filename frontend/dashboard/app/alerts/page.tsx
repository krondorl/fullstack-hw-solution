import type { Metadata } from "next";
import { AlertsContainer } from "./alerts-container";

export const metadata: Metadata = {
  title: "Alerts",
};

export default function AlertsPage() {
  return (
    <>
      <h1>Alerts</h1>
      <AlertsContainer />
    </>
  );
}
