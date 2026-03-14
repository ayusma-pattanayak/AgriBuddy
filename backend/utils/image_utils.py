from PIL import Image
from io import BytesIO
from fastapi import UploadFile

async def uploadfile_to_pil(file: UploadFile) -> Image.Image:
    return Image.open(BytesIO(await file.read()))
