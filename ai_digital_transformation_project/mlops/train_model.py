
import joblib
from sklearn.linear_model import LogisticRegression
from sklearn.datasets import make_classification

X, y = make_classification(n_samples=1000, n_features=4, random_state=42)
model = LogisticRegression()
model.fit(X, y)
joblib.dump(model, "credit_risk_model.pkl")
