from application_services.weather_service import get_weather
from infrastructure_service.llm_service import ask_llm
from prompts.weather_prompts import WEATHER_ANSWER_PROMPT

def weather_tool(user_query: str, lat: float, lon: float):
    # 1. fetch all weather data
    weather_data = get_weather(lat, lon)
    
    # 2. pass user question + weather data to Gemini
    prompt = WEATHER_ANSWER_PROMPT.format(
        user_query=user_query,
        weather_data=weather_data
    )
    
    # 3. Gemini gives exact answer based on question
    response = ask_llm(prompt)
    
    return {"message": response, "data": weather_data}