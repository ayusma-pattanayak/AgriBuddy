from transformers import CLIPModel, CLIPProcessor



clip_model = None
clip_processor = None

def get_clip():
    global clip_model, clip_processor

    if clip_model is None:
        print("Loading CLIP model...")
        clip_model = CLIPModel.from_pretrained("openai/clip-vit-base-patch32")
        clip_processor = CLIPProcessor.from_pretrained("openai/clip-vit-base-patch32")
        print("CLIP loaded!")

    return clip_model, clip_processor