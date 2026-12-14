"use client";

import { useState, useTransition, type SubmitEvent } from "react";
import type { Sensor } from "../sensors/sensors-service";
import { submitReading } from "./actions";
import { ReadingForm } from "./reading-form";
import type { SubmissionResult } from "./readings-state";

export function ReadingFormContainer({ sensors }: { sensors: Sensor[] }) {
  const [pending, startTransition] = useTransition();
  const [result, setResult] = useState<SubmissionResult | null>(null);

  function handleSubmit(event: SubmitEvent<HTMLFormElement>) {
    event.preventDefault();
    const form = event.currentTarget;
    const formData = new FormData(form);
    setResult(null);

    startTransition(async () => {
      try {
        const submission = await submitReading(formData);
        if (submission.status === "success") {
          form.reset();
        }
        setResult(submission);
      } catch {
        setResult({ status: "error", message: "Could not submit the reading. Please try again." });
      }
    });
  }

  return <ReadingForm sensors={sensors} pending={pending} result={result} onSubmit={handleSubmit} />;
}
