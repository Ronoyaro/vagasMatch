export type AnalysisRequirementStatus = "FOUND" | "PARTIAL" | "NOT_FOUND_IN_PROFILE";

export type AnalysisRequirementForScore = { evidenceStatus: AnalysisRequirementStatus };

export function calculateAnalysisScore(requirements: readonly AnalysisRequirementForScore[]): number {
  if (requirements.length === 0) return 0;
  const found = requirements.filter((requirement) => requirement.evidenceStatus === "FOUND").length;
  const partial = requirements.filter((requirement) => requirement.evidenceStatus === "PARTIAL").length;
  return Math.round(((found + partial * 0.6) / requirements.length) * 100);
}
