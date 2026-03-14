def select_tool(query: str) -> str:
    query = query.lower()
    if "weather" in query or "rain" in query or "temperature" in query:
        return "weather"
    if "soil" in query or "fertility" in query:
        return "soil"
    if "disease" in query or "leaf" in query:
        return "disease"
    
    return ""