import assert from "node:assert/strict";
import { test } from "node:test";
import { renderToStaticMarkup } from "react-dom/server";
import { SensorsList } from "./sensors-list";

test("renders a name and type for every sensor", () => {
  const html = renderToStaticMarkup(
    <SensorsList
      state={{
        status: "ready",
        sensors: [
          { id: "1", name: "Roof", type: "TEMPERATURE" },
          { id: "2", name: "Lobby", type: "HUMIDITY" },
        ],
      }}
    />,
  );

  assert.match(html, /<th scope="col"[^>]*>Name<\/th>/);
  assert.match(html, /<th scope="col"[^>]*>Type<\/th>/);
  assert.match(html, /<td[^>]*>Roof<\/td><td[^>]*>TEMPERATURE<\/td>/);
  assert.match(html, /<td[^>]*>Lobby<\/td><td[^>]*>HUMIDITY<\/td>/);
});

test("renders a loading status while sensors are pending", () => {
  const html = renderToStaticMarkup(<SensorsList state={{ status: "loading" }} />);
  assert.equal(html, '<p role="status">Loading sensors…</p>');
});

test("renders an alert when sensors fail to load", () => {
  const html = renderToStaticMarkup(<SensorsList state={{ status: "error" }} />);
  assert.equal(html, '<p role="alert">Could not load sensors.</p>');
});

test("renders an empty message when there are no sensors", () => {
  const html = renderToStaticMarkup(<SensorsList state={{ status: "empty" }} />);
  assert.equal(html, "<p>No sensors found.</p>");
});
