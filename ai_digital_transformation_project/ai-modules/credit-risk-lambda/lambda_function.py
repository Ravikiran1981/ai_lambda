
import json
import joblib
import boto3

s3 = boto3.client('s3')
s3.download_file("ml-models-fiserv", "credit_risk_model.pkl", "/tmp/model.pkl")
model = joblib.load("/tmp/model.pkl")

def lambda_handler(event, context):
    data = json.loads(event['body'])
    features = [data['age'], data['income'], data['loan_amount'], data['credit_score']]
    prediction = model.predict([features])[0]
    return {
        'statusCode': 200,
        'body': json.dumps({'risk': prediction})
    }
