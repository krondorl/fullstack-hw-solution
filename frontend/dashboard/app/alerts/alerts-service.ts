export type Alert = {
  id: number;
  sensorId: string | null;
  message: string;
  timestamp: string;
};

export async function fetchAlerts(signal: AbortSignal): Promise<Alert[]> {
  const response = await fetch("/api/alerts", { cache: "no-store", signal });

  if (!response.ok) {
    throw new Error(`Alert request failed with status ${response.status}`);
  }

  return response.json();
}
