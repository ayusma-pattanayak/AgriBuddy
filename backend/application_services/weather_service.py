import requests

import httpx

async def get_weather():
    url = (
        "https://api.open-meteo.com/v1/forecast?"
        "latitude=20.2961&longitude=85.8245&current_weather=true"
    )

    async with httpx.AsyncClient() as client:
        response = await client.get(url)

    if response.status_code != 200:
        return {"error": "Failed to fetch weather data"}

    data = response.json()
    current = data.get("current_weather", {})

    return {
        "temperature": current.get("temperature"),
        "windspeed": current.get("windspeed"),
        "winddirection": current.get("winddirection"),
        "weathercode": current.get("weathercode"),
        "time": current.get("time"),
        "message": "Weather fetched successfully"
    }