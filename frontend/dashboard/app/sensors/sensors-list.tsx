import type { SensorsState } from "./sensors-state";

export function SensorsList({ state }: { state: SensorsState }) {
  if (state.status === "loading") {
    return <p role="status">Loading sensors…</p>;
  }

  if (state.status === "error") {
    return <p role="alert">Could not load sensors.</p>;
  }

  if (state.status === "empty") {
    return <p>No sensors found.</p>;
  }

  return (
    <table aria-label="Sensors" className="w-full max-w-2xl text-left">
      <thead>
        <tr className="border-b border-neutral-300">
          <th scope="col" className="py-2 pr-6">Name</th>
          <th scope="col" className="py-2">Type</th>
        </tr>
      </thead>
      <tbody>
        {state.sensors.map((sensor) => (
          <tr key={sensor.id} className="border-b border-neutral-200">
            <td className="py-2 pr-6">{sensor.name}</td>
            <td className="py-2">{sensor.type}</td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}
