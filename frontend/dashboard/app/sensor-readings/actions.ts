"use server";

import { refresh } from "next/cache";
import { createReading } from "./readings-state";

export async function submitReading(formData: FormData) {
  const result = await createReading(formData);
  if (result.status === "success") {
    refresh();
  }
  return result;
}
