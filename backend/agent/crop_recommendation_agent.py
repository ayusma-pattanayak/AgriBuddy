from tools.crop_recommendation_tool import predict_crop

def recommend_crop_by_soil(soil_type):
    # agent logic (e.g., decide tool, parameters)
    return predict_crop(soil_type)