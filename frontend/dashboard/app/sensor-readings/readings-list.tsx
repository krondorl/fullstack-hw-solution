import type { ReadingsState } from "./readings-state";

export function ReadingsList({ state }: { state: ReadingsState }) {
  if (state.status === "loading") {
    return <p role="status">Loading readings…</p>;
  }

  if (state.status === "error") {
    return <p role="alert">Could not load readings. Reload the page to try again.</p>;
  }

  if (state.status === "empty") {
    return <p>No readings found.</p>;
  }

  return (
    <div className="overflow-x-auto">
      <table aria-label="Recorded readings" className="w-full max-w-3xl text-left">
        <thead>
          <tr className="border-b border-neutral-300">
            <th scope="col" className="py-2 pr-6">ID</th>
            <th scope="col" className="py-2 pr-6">Sensor ID</th>
            <th scope="col" className="py-2 pr-6">Value</th>
            <th scope="col" className="py-2">Timestamp</th>
          </tr>
        </thead>
        <tbody>
          {state.readings.map((reading) => (
            <tr key={reading.id} className="border-b border-neutral-200">
              <td className="py-2 pr-6">{reading.id}</td>
              <td className="py-2 pr-6">{reading.sensorId}</td>
              <td className="py-2 pr-6">{reading.value}</td>
              <td className="py-2">
                <time dateTime={reading.timestamp}>{reading.timestamp.replace("T", " ")}</time>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
