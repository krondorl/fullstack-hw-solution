import type { Metadata } from "next";
import { Suspense } from "react";
import { SensorsList } from "./sensors-list";
import { loadSensors } from "./sensors-state";

export const metadata: Metadata = {
  title: "Sensors",
};

async function SensorsContent() {
  const state = await loadSensors();
  return <SensorsList state={state} />;
}

export default function SensorsPage() {
  return (
    <>
      <h1>Sensors</h1>
      <Suspense fallback={<SensorsList state={{ status: "loading" }} />}>
        <SensorsContent />
      </Suspense>
    </>
  );
}
