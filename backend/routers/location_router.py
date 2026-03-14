from fastapi import APIRouter

router = APIRouter(prefix="/location")

@router.post("/update")
def update_location(lat: float, lon: float):
    print("Location saved:", lat, lon)
    return {"message": "Location updated"}

@router.post("/delete")
def delete_location(lat:float,lon:float):
    print("Location deleted:")
    return{"message":"Location deleted"}