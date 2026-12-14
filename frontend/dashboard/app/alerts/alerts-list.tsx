import type { AlertsState } from "./alerts-state";

export function AlertsList({ state }: { state: AlertsState }) {
  if (state.status === "loading") {
    return <p role="status">Loading alerts…</p>;
  }

  if (state.status === "error") {
    return <p role="alert">Could not load alerts. Retrying automatically.</p>;
  }

  return (
    <>
      {state.refreshFailed && (
        <p role="alert" className="mb-2">Could not refresh alerts. Retrying automatically.</p>
      )}
      {state.alerts.length === 0 ? (
        <p>No alerts found.</p>
      ) : (
        <div className="overflow-x-auto">
          <table aria-label="Alerts" className="w-full max-w-3xl text-left">
            <thead>
              <tr className="border-b border-neutral-300">
                <th scope="col" className="py-2 pr-6">Message</th>
                <th scope="col" className="py-2 pr-6">Sensor ID</th>
                <th scope="col" aria-sort="descending" className="py-2">Timestamp</th>
              </tr>
            </thead>
            <tbody>
              {state.alerts.map((alert) => (
                <tr key={alert.id} className="border-b border-neutral-200">
                  <td className="py-2 pr-6">{alert.message}</td>
                  <td className="py-2 pr-6">{alert.sensorId ?? "Unknown sensor"}</td>
                  <td className="py-2 whitespace-nowrap">
                    <time dateTime={alert.timestamp}>{alert.timestamp.replace("T", " ")}</time>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </>
  );
}
