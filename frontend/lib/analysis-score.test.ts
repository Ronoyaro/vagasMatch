import assert from "node:assert/strict";
import test from "node:test";
import { calculateAnalysisScore } from "./analysis-score";

test("returns zero when an analysis has no requirements", () => {
  assert.equal(calculateAnalysisScore([]), 0);
});

test("scores fully matched requirements at one hundred", () => {
  assert.equal(calculateAnalysisScore([{ evidenceStatus: "FOUND" }, { evidenceStatus: "FOUND" }]), 100);
});

test("weights partial evidence at sixty percent", () => {
  assert.equal(calculateAnalysisScore([{ evidenceStatus: "FOUND" }, { evidenceStatus: "PARTIAL" }, { evidenceStatus: "NOT_FOUND_IN_PROFILE" }]), 53);
});
