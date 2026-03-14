import pickle
from keras.models import load_model
from keras.layers import Dense
import logging
import os
logger = logging.getLogger("uvicorn.error")

crop_model = None
soil_encoder = None
crop_encoder = None

def get_crop_model():
    global crop_model, soil_encoder, crop_encoder
    if crop_model is None :
        logger.info("LOADING MODEL AND ENCODERS")
        logger.info("📂 Encoder path: %s", os.path.abspath("model/soil_encoder.pkl"))
        crop_model = load_model("model/crop_model.h5")
        with open("model/soil_encoder.pkl", "rb") as f:
            soil_encoder = pickle.load(f)
            logger.info("🧠 soil_encoder classes: %s", soil_encoder.classes_)
        with open("model/crop_encoder.pkl", "rb") as f:
            crop_encoder = pickle.load(f)
            logger.info("soil_encoder classes:", soil_encoder.classes_)
    return crop_model,crop_encoder,soil_encoder
