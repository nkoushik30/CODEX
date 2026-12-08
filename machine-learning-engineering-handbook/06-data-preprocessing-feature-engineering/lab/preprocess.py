"""A compact training-only preprocessing pipeline example."""
from sklearn.compose import ColumnTransformer
from sklearn.impute import SimpleImputer
from sklearn.pipeline import Pipeline
from sklearn.preprocessing import StandardScaler, OneHotEncoder
from sklearn.linear_model import LogisticRegression


def make_model():
    numeric = Pipeline([("impute", SimpleImputer(strategy="median", add_indicator=True)), ("scale", StandardScaler())])
    categorical = Pipeline([("impute", SimpleImputer(strategy="most_frequent")), ("encode", OneHotEncoder(handle_unknown="ignore"))])
    features = ColumnTransformer([("numeric", numeric, ["age", "amount"]), ("category", categorical, ["channel"])])
    return Pipeline([("features", features), ("classifier", LogisticRegression(random_state=7))])
