
# AI-Powered Digital Transformation – Fiserv

## 📦 Project Modules

### 1. Document Summarization
Located in `ai-modules/document-summarizer/`, this module uses LangChain and OpenAI to summarize banking documents like loan applications.

### 2. RAG Chatbot
Located in `ai-modules/rag-chatbot/`, this RAG-based chatbot uses LangChain with FAISS to answer customer questions using internal knowledge base files.

### 3. Real-Time Credit Risk Scoring
- `ai-modules/credit-risk-lambda/`: AWS Lambda code for serving ML model.
- `backend-microservices/credit-risk-service/`: Spring Boot service to invoke the Lambda function and return results to UI or APIs.

### 4. MLOps Pipeline
Found in `mlops/`, includes training and CI/CD Jenkins pipeline for deploying model to S3 and updating Lambda.

---

## 🚀 Setup Instructions

1. Clone the repo and install Python dependencies:
```bash
pip install langchain openai faiss-cpu scikit-learn joblib boto3
```

2. Configure OpenAI API key:
```bash
export OPENAI_API_KEY="your-key"
```

3. Run summarization:
```bash
cd ai-modules/document-summarizer
python summarize_documents.py
```

4. Run chatbot:
```bash
cd ai-modules/rag-chatbot
python chatbot_rag.py
```

5. Train ML model:
```bash
cd mlops
python train_model.py
```

6. Deploy Lambda using Jenkinsfile or manually via AWS CLI.

7. Run Spring Boot microservice and test Lambda integration.

--- 
This project is modular and can be extended for full-stack AI deployment across enterprises.
