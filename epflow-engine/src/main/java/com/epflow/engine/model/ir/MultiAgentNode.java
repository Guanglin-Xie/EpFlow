package com.epflow.engine.model.ir;

import java.util.ArrayList;
import java.util.List;

public class MultiAgentNode extends AbstractNode {
    private String topologyType;
    private List<String> agentNames = new ArrayList<>();
    private boolean asyncMode = false;
    private int timeoutSeconds = 120;
    private String fallbackStrategy = "manual";
    private String callbackEvent = "";

    public String getTopologyType() { return topologyType; }
    public void setTopologyType(String topologyType) { this.topologyType = topologyType; }
    public List<String> getAgents() { return agentNames; }
    public void setAgents(List<String> agentNames) { this.agentNames = agentNames; }

    public boolean isAsyncMode() { return asyncMode; }
    public void setAsyncMode(boolean asyncMode) { this.asyncMode = asyncMode; }
    public int getTimeoutSeconds() { return timeoutSeconds; }
    public void setTimeoutSeconds(int timeoutSeconds) { this.timeoutSeconds = timeoutSeconds; }
    public String getFallbackStrategy() { return fallbackStrategy; }
    public void setFallbackStrategy(String fallbackStrategy) { this.fallbackStrategy = fallbackStrategy; }
    public String getCallbackEvent() { return callbackEvent; }
    public void setCallbackEvent(String callbackEvent) { this.callbackEvent = callbackEvent; }
}