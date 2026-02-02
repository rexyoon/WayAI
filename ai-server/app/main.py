from fastapi import FastAPI
from pydantic import BaseModel

app = FastAPI(title="WayAI AI Server", version="0.1.0")


@app.get("/health")
def health():
    return {"status": "ok"}


class PredictRequest(BaseModel):
    user_id: int
    weight_kg: float


@app.post("/predict")
def predict(req: PredictRequest):
    # 지금은 연동 테스트용 더미 응답
    return {
        "user_id": req.user_id,
        "input_weight_kg": req.weight_kg,
        "message": "AI server received data successfully"
    }
