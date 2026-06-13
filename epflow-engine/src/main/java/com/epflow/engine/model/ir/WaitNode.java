package com.epflow.engine.model.ir;

public class WaitNode extends AbstractNode {
    private String eventName;
    private int timeoutSeconds;

    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }

    public int getTimeoutSeconds() { return timeoutSeconds; }
    public void setTimeoutSeconds(int timeoutSeconds) { this.timeoutSeconds = timeoutSeconds; }
}