# services/llm_service.py
import os
import google.generativeai as genai
from dotenv import load_dotenv

load_dotenv()

genai.configure(api_key=os.getenv("GEMINI_API_KEY"))

model = genai.GenerativeModel("gemini-1.5-flash")  # free and fast

def ask_llm(prompt: str, max_tokens: int = 300) -> str:
    response = model.generate_content(prompt)
    return response.text.strip()