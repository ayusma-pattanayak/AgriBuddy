from fastapi import FastAPI
from routers.location_router import router as location_router
from routers.chat_agent_router import router as chat_agent_router
from routers.weather_router import router as weather_router
from routers.soil_analysis_router import router as soil_detection_router

app = FastAPI()  # FastAPI app


app.include_router(location_router)
app.include_router(chat_agent_router)
app.include_router(weather_router)
app.include_router(soil_detection_router)