from fastapi import APIRouter, File, UploadFile
from application_services.soil_analysis_service import analysis_soil
from utils.image_utils import uploadfile_to_pil



router = APIRouter()

@router.post("/soil-detect")
async def soil_detect(file: UploadFile = File(...)):
    image = await uploadfile_to_pil(file)
    predicted_label = analysis_soil(image)
    return {"label": predicted_label
    }