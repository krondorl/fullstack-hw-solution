import { useQuery } from "@tanstack/react-query";
import { fetchAlerts, type Alert } from "./alerts-service";

export type AlertsState =
  | { status: "loading" }
  | { status: "error" }
  | { status: "loaded"; alerts: Alert[]; refreshFailed: boolean };

function newestFirst(alerts: Alert[]) {
  // The backend sends ISO local timestamps, which sort in calendar order as strings.
  return [...alerts].sort((a, b) => b.timestamp.localeCompare(a.timestamp) || b.id - a.id);
}

export function useAlerts(): AlertsState {
  const { data, isError } = useQuery({
    queryKey: ["alerts"],
    queryFn: ({ signal }) => fetchAlerts(signal),
    select: newestFirst,
    refetchInterval: 5_000,
    refetchIntervalInBackground: true,
    refetchOnWindowFocus: false,
    retry: false,
  });

  if (data === undefined) {
    return { status: isError ? "error" : "loading" };
  }

  return { status: "loaded", alerts: data, refreshFailed: isError };
}
