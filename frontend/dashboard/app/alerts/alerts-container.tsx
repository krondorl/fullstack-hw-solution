"use client";

import { QueryClient, QueryClientProvider } from "@tanstack/react-query";
import { useState } from "react";
import { AlertsList } from "./alerts-list";
import { useAlerts } from "./alerts-state";

function AlertsContent() {
  return <AlertsList state={useAlerts()} />;
}

export function AlertsContainer() {
  const [queryClient] = useState(() => new QueryClient());

  return (
    <QueryClientProvider client={queryClient}>
      <AlertsContent />
    </QueryClientProvider>
  );
}
