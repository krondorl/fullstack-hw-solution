import { fetchSensors, type Sensor } from "./sensors-service";

export type SensorsState =
  | { status: "loading" }
  | { status: "error" }
  | { status: "empty" }
  | { status: "ready"; sensors: Sensor[] };

export async function loadSensors(): Promise<Exclude<SensorsState, { status: "loading" }>> {
  try {
    const sensors = await fetchSensors();
    return sensors.length === 0 ? { status: "empty" } : { status: "ready", sensors };
  } catch {
    return { status: "error" };
  }
}
