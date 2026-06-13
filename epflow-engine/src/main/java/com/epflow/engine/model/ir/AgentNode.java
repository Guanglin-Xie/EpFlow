package com.epflow.engine.model.ir;

import java.util.ArrayList;
import java.util.List;

public class AgentNode extends AbstractNode {
    private String agentName;
    private String engine;
    private String systemPrompt;
    private String outputSchema;
    private String memoryType = "short_term";
    private List<String> tools = new ArrayList<>();
    private boolean asyncMode = false;
    private int timeoutSeconds = 60;
    private String fallbackStrategy = "manual";
    private String callbackEvent = "";

    public String getAgentName() { return agentName; }
    public void setAgentName(String agentName) { this.agentName = agentName; }
    public String getEngine() { return engine; }
    public void setEngine(String engine) { this.engine = engine; }
    public String getSystemPrompt() { return systemPrompt; }
    public void setSystemPrompt(String systemPrompt) { this.systemPrompt = systemPrompt; }
    public String getOutputSchema() { return outputSchema; }
    public void setOutputSchema(String outputSchema) { this.outputSchema = outputSchema; }
    public String getMemoryType() { return memoryType; }
    public void setMemoryType(String memoryType) { this.memoryType = memoryType; }
    public List<String> getTools() { return tools; }
    public void setTools(List<String> tools) { this.tools = tools; }

    public boolean isAsyncMode() { return asyncMode; }
    public void setAsyncMode(boolean asyncMode) { this.asyncMode = asyncMode; }
    public int getTimeoutSeconds() { return timeoutSeconds; }
    public void setTimeoutSeconds(int timeoutSeconds) { this.timeoutSeconds = timeoutSeconds; }
    public String getFallbackStrategy() { return fallbackStrategy; }
    public void setFallbackStrategy(String fallbackStrategy) { this.fallbackStrategy = fallbackStrategy; }
    public String getCallbackEvent() { return callbackEvent; }
    public void setCallbackEvent(String callbackEvent) { this.callbackEvent = callbackEvent; }
}