from tools.soil_analysis_tool import predict_soil

def analysis_soil_type(image):
    labels = [
        "sandy",
        "clay",
        "loam",
        "black",
        "red"
          ]

    return predict_soil(image, labels)