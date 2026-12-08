import tensorflow as tf
from tensorflow import keras


def build_classifier(input_features: int) -> keras.Model:
    inputs = keras.Input(shape=(input_features,), name='features')
    hidden = keras.layers.Dense(16, activation='relu')(inputs)
    logits = keras.layers.Dense(1, name='logit')(hidden)
    model = keras.Model(inputs, logits)
    model.compile(optimizer=keras.optimizers.Adam(learning_rate=1e-3),
                  loss=keras.losses.BinaryCrossentropy(from_logits=True),
                  metrics=[keras.metrics.AUC(name='auc')])
    return model
