const readingsUrl = "http://localhost:8080/sensor-readings";

type NewReading = {
  sensorId: string;
  value: number;
  timestamp: string;
};

export type Reading = NewReading & { id: number };

export async function fetchReadings(): Promise<Reading[]> {
  const response = await fetch(readingsUrl, { cache: "no-store" });

  if (!response.ok) {
    throw new Error(`Reading request failed with status ${response.status}`);
  }

  return response.json();
}

export async function saveReading(reading: NewReading) {
  const response = await fetch(readingsUrl, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(reading),
  });

  if (!response.ok) {
    throw new Error(`Reading submission failed with status ${response.status}`);
  }
}
