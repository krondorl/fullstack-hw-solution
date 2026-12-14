import assert from "node:assert/strict";
import { test } from "node:test";
import { fetchSensors } from "./sensors-service";

test("fetches and returns all sensors from the backend", async (t) => {
  const sensors = [
    { id: "1", name: "Roof", type: "TEMPERATURE" },
    { id: "2", name: "Lobby", type: "HUMIDITY" },
  ];
  const request = t.mock.method(globalThis, "fetch", async () =>
    Response.json(sensors),
  );

  assert.deepEqual(await fetchSensors(), sensors);
  assert.equal(request.mock.callCount(), 1);
  assert.deepEqual(request.mock.calls[0].arguments, [
    "http://localhost:8080/sensors",
    { cache: "no-store" },
  ]);
});

test("rejects unsuccessful backend responses", async (t) => {
  t.mock.method(globalThis, "fetch", async () =>
    new Response(null, { status: 503 }),
  );

  await assert.rejects(fetchSensors(), {
    message: "Sensor request failed with status 503",
  });
});
