import numpy as np
from infrastructure_service.crop_model_service import get_crop_model
import logging
logger = logging.getLogger("uvicorn.error")



def predict_crop(soil_type):
    model, soil_encoder, crop_encoder = get_crop_model()
    soil_type = soil_type.lower().replace(" soil", "").strip()
    logger.info("🌱 Normalized soil type: %r", soil_type)

    soil_encoded = soil_encoder.transform([soil_type])
    logger.info("🔢 Encoded soil: %s", soil_encoded)

    # ✅ Predict
    preds = model.predict(soil_encoded.reshape(-1, 1))

    # ✅ Convert probabilities → class index
    crop_index = np.argmax(preds, axis=1)

    # ✅ Decode crop
    crop = crop_encoder.inverse_transform(crop_index)

    return crop.tolist()