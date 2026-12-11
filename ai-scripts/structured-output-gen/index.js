import "dotenv/config";
import { GoogleGenAI } from "@google/genai";
import { safeJsonParse } from "./utils.js";

// Automatically picks up GEMINI_API_KEY from your .env file
const ai = new GoogleGenAI({});

async function extractProfile(userText) {
  const response = await ai.models.generateContent({
    model: "gemini-3.5-flash-lite",
    contents: `Extract user details from this text: "${userText}"`,
    config: {
      responseMimeType: "application/json",
      responseSchema: {
        type: "object",
        properties: {
          name: { type: "string" },
          role: { type: "string" },
          skills: {
            type: "array",
            items: { type: "string" },
          },
        },
        required: ["name", "role", "skills"],
      },
    },
  });

  // Pass the raw string response into your helper
  const structuredData = safeJsonParse(response.text);

  if (structuredData) {
    console.log("Parsed Object:", structuredData);
    console.log("Name:", structuredData.name);
    console.log("First Skill:", structuredData.skills[0]);
  }
}

extractProfile(
  "Hi, I'm Ananya, a Fullstack Developer skilled in Java, React, and SQL.",
);
