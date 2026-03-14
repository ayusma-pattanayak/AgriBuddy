from infrastructure_service.clip_service import get_clip
import torch


def predict_soil(image, labels):
    """
    Executes soil detection using CLIP.
    - image: PIL Image
    - labels: list of soil labels (decided by agent)
    """

    model, processor = get_clip()

    inputs = processor(
        text=labels,
        images=image,
        return_tensors="pt",
        padding=True
    )

    with torch.no_grad():
        outputs = model(**inputs)

    logits = outputs.logits_per_image
    probs = logits.softmax(dim=1)

    best_index = probs[0].argmax().item()
    return labels[best_index]