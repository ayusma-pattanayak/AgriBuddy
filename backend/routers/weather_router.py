from fastapi import APIRouter
from application_services.weather_service import get_weather

router = APIRouter()

@router.get("/weather")
async def weather():
    return await get_weather()