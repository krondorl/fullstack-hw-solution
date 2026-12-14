export async function GET(request: Request) {
  const headers = { "Cache-Control": "no-store" };

  try {
    const response = await fetch("http://localhost:8080/alerts", {
      cache: "no-store",
      signal: AbortSignal.any([request.signal, AbortSignal.timeout(5_000)]),
    });

    if (response.ok) {
      return Response.json(await response.json(), { headers });
    }
  } catch {
    // The backend may be unreachable or return an invalid JSON response.
  }

  return Response.json({ message: "Could not load alerts." }, { status: 502, headers });
}
