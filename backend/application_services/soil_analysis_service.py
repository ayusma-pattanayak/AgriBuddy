import logging
from agent.crop_recommendation_agent import recommend_crop_by_soil

logger = logging.getLogger("uvicorn.error")

from agent.soil_analysis_agent import analysis_soil_type
def analysis_soil(image):
    """
    Application service for soil detection.
    Orchestrates the soil detection use-case.
    """

    soil_type = analysis_soil_type(image)
    logger.info(f"Predicted soil type: {soil_type}")
    crops = recommend_crop_by_soil(soil_type)
    logger.info(f"Recommended crops: {crops}")

    return {
        "soil_type": soil_type,
        "crop recommendations" : crops
    }