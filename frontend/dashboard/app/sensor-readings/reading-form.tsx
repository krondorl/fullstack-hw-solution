import type { SubmitEventHandler } from "react";
import type { Sensor } from "../sensors/sensors-service";
import type { SubmissionResult } from "./readings-state";

const fieldClass = "block w-full rounded border border-neutral-400 px-3 py-2";

type ReadingFormProps = {
  sensors: Sensor[];
  pending: boolean;
  result: SubmissionResult | null;
  onSubmit: SubmitEventHandler<HTMLFormElement>;
};

export function ReadingForm({ sensors, pending, result, onSubmit }: ReadingFormProps) {
  return (
    <form onSubmit={onSubmit} className="max-w-sm">
      <fieldset disabled={pending} className="space-y-4 disabled:opacity-70">
        <legend className="mb-3 text-lg font-semibold">Add a reading</legend>
        <label className="block">
          Sensor
          <select name="sensorId" className={fieldClass} defaultValue="" required>
            <option value="" disabled>Select a sensor</option>
            {sensors.map((sensor) => (
              <option key={sensor.id} value={sensor.id}>{sensor.name}</option>
            ))}
          </select>
        </label>
        <label className="block">
          Value
          <input name="value" type="number" step="any" className={fieldClass} required />
        </label>
        <label className="block">
          Timestamp
          <input name="timestamp" type="datetime-local" step="1" className={fieldClass} required />
        </label>
        <button type="submit" className="rounded bg-neutral-900 px-4 py-2 font-medium text-white">
          {pending ? "Submitting…" : "Submit reading"}
        </button>
      </fieldset>
      {result?.status === "error" && <p role="alert" className="mt-3 text-red-700">{result.message}</p>}
      {result?.status === "success" && <p role="status" className="mt-3">Reading saved.</p>}
    </form>
  );
}
