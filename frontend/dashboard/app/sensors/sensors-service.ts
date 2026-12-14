export type Sensor = {
  id: string;
  name: string;
  type: string;
};

export async function fetchSensors(): Promise<Sensor[]> {
  const response = await fetch("http://localhost:8080/sensors", {
    cache: "no-store",
  });

  if (!response.ok) {
    throw new Error(`Sensor request failed with status ${response.status}`);
  }

  return response.json();
}
