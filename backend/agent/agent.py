


from tools.weather_tool import weather_tool
from prompts.agent_prompts import SELECT_TOOL_PROMPT, GENERAL_ANSWER_PROMPT
from infrastructure_service.llm_service import ask_llm


def select_tool(user_query: str) -> str:
    prompt = SELECT_TOOL_PROMPT.format(user_query=user_query)
    tool = ask_llm(prompt, max_tokens=10)
    return tool.lower().strip()


def agent_process(user_query: str,lat: float=None, lon: float=None):
    tool = select_tool(user_query)

    if tool == "weather":
        return weather_tool(user_query,lat,lon)
    if tool == "soil":
         return {"soil": "calling image detection model"}
    if tool == "disease":
         return {"disease": "calling image detection model"}
    return {"message": "Sorry, I can't understand the question."}
        
