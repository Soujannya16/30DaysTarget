export function safeJsonParse(aiText) {
  try {
    const cleaned = aiText.replace(/```json|```/g, "").trim();
    return JSON.parse(cleaned);
  } catch (error) {
    console.error("Failed to parse JSON:", aiText);
    return null;
  }
}
