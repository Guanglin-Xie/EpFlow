package com.epflow.engine.model.ir;

public class AiServiceNode extends AbstractNode {
    private String serviceName;
    private String endpoint;
    private boolean asyncMode = false;
    private int timeoutSeconds = 30;
    private String fallbackStrategy = "none";
    private String callbackEvent = "";

    public String getServiceName() { return serviceName; }
    public void setServiceName(String serviceName) { this.serviceName = serviceName; }
    public String getEndpoint() { return endpoint; }
    public void setEndpoint(String endpoint) { this.endpoint = endpoint; }

    public boolean isAsyncMode() { return asyncMode; }
    public void setAsyncMode(boolean asyncMode) { this.asyncMode = asyncMode; }
    public int getTimeoutSeconds() { return timeoutSeconds; }
    public void setTimeoutSeconds(int timeoutSeconds) { this.timeoutSeconds = timeoutSeconds; }
    public String getFallbackStrategy() { return fallbackStrategy; }
    public void setFallbackStrategy(String fallbackStrategy) { this.fallbackStrategy = fallbackStrategy; }
    public String getCallbackEvent() { return callbackEvent; }
    public void setCallbackEvent(String callbackEvent) { this.callbackEvent = callbackEvent; }
}