
from agent.agent import agent_process
from fastapi import APIRouter

router = APIRouter(prefix="/query")

@router.post("/chat")
def ask(query: str, lat: float=None, lon: float=None):
     return agent_process(query, lat, lon)