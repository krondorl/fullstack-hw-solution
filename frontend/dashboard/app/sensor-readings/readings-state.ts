import { fetchReadings, saveReading, type Reading } from "./readings-service";

export type ReadingsState =
  | { status: "loading" }
  | { status: "error" }
  | { status: "empty" }
  | { status: "ready"; readings: Reading[] };

export type SubmissionResult =
  | { status: "error"; message: string }
  | { status: "success" };

export async function loadReadings(): Promise<Exclude<ReadingsState, { status: "loading" }>> {
  try {
    const readings = await fetchReadings();
    return readings.length === 0 ? { status: "empty" } : { status: "ready", readings };
  } catch {
    return { status: "error" };
  }
}

export async function createReading(formData: FormData): Promise<SubmissionResult> {
  const sensorId = formData.get("sensorId");
  if (typeof sensorId !== "string" ||
      !/^[0-9a-f]{8}-(?:[0-9a-f]{4}-){3}[0-9a-f]{12}$/i.test(sensorId)) {
    return { status: "error", message: "Select a sensor." };
  }

  const rawValue = formData.get("value");
  const value = typeof rawValue === "string" && rawValue.trim() !== ""
    ? Number(rawValue)
    : NaN;
  if (!Number.isFinite(value)) {
    return { status: "error", message: "Enter a valid number for the reading." };
  }

  const timestamp = formData.get("timestamp");
  if (typeof timestamp !== "string" ||
      !/^\d{4}-\d{2}-\d{2}T\d{2}:\d{2}(:\d{2})?$/.test(timestamp)) {
    return { status: "error", message: "Enter a valid date and time." };
  }

  // Use UTC for the calendar check so daylight saving time cannot shift the input.
  const date = new Date(`${timestamp}Z`);
  if (!Number.isFinite(date.getTime()) || !date.toISOString().startsWith(timestamp)) {
    return { status: "error", message: "Enter a valid date and time." };
  }

  try {
    await saveReading({ sensorId, value, timestamp });
  } catch {
    return { status: "error", message: "Could not save the reading. Please try again." };
  }

  return { status: "success" };
}
