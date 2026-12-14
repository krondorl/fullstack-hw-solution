import type { Metadata } from "next";
import { Suspense } from "react";
import { loadSensors } from "../sensors/sensors-state";
import { ReadingFormContainer } from "./reading-form-container";
import { ReadingsList } from "./readings-list";
import { loadReadings } from "./readings-state";

export const metadata: Metadata = {
  title: "Sensor Readings",
};

async function ReadingFormContent() {
  const state = await loadSensors();

  if (state.status === "error") {
    return <p role="alert">Could not load sensors. Reload the page to try again.</p>;
  }

  if (state.status === "empty") {
    return <p>No sensors are available for a new reading.</p>;
  }

  return <ReadingFormContainer sensors={state.sensors} />;
}

async function ReadingsContent() {
  return <ReadingsList state={await loadReadings()} />;
}

export default function SensorReadingsPage() {
  return (
    <>
      <h1>Sensor Readings</h1>
      <Suspense fallback={<p role="status">Loading sensors…</p>}>
        <ReadingFormContent />
      </Suspense>
      <section aria-labelledby="recorded-readings" className="my-8">
        <h2 id="recorded-readings" className="mb-2 text-lg font-semibold">Recorded readings</h2>
        <Suspense fallback={<ReadingsList state={{ status: "loading" }} />}>
          <ReadingsContent />
        </Suspense>
      </section>
    </>
  );
}
