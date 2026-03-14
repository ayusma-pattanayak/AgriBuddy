import pickle
import pandas as pd
from sklearn.preprocessing import LabelEncoder
from sklearn.model_selection import train_test_split

from keras.models import Sequential
from keras.layers import Dense


# Load dataset
df = pd.read_csv("data/soil_crop.csv")

soil_encoder = LabelEncoder()
crop_encoder = LabelEncoder()

df["soil_encoded"] = soil_encoder.fit_transform(df["soil_type"])
df["crop_encoded"] = crop_encoder.fit_transform(df["crop"])

X = df["soil_encoded"].values
y = df["crop_encoded"].values

X_train, X_test, y_train, y_test = train_test_split(
    X, y, test_size=0.2, random_state=42
)

X_train = X_train.reshape(-1, 1)
X_test = X_test.reshape(-1, 1)

model = Sequential([
    Dense(8, activation="relu", input_shape=(1,)),
    Dense(8, activation="relu"),
    Dense(len(df["crop_encoded"].unique()), activation="softmax")
])

model.compile(
    optimizer="adam",
    loss="sparse_categorical_crossentropy",
    metrics=["accuracy"]
)

model.fit(X_train, y_train, epochs=50, batch_size=4)

loss, accuracy = model.evaluate(X_test, y_test)
print("Test Accuracy:", accuracy)

model.save("model/crop_model.h5")

with open("model/soil_encoder.pkl", "wb") as f:
    pickle.dump(soil_encoder, f)

with open("model/crop_encoder.pkl", "wb") as f:
    pickle.dump(crop_encoder, f)


print(df.head())
print(df.info())