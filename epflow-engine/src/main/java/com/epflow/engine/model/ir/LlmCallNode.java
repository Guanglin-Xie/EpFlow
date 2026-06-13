package com.epflow.engine.model.ir;

public class LlmCallNode extends AbstractNode {
    private String promptTemplate;
    private String outputSchema;
    private boolean asyncMode = false;
    private int timeoutSeconds = 30;
    private String fallbackStrategy = "none";
    private String callbackEvent = "";

    public String getPromptTemplate() { return promptTemplate; }
    public void setPromptTemplate(String promptTemplate) { this.promptTemplate = promptTemplate; }
    public String getOutputSchema() { return outputSchema; }
    public void setOutputSchema(String outputSchema) { this.outputSchema = outputSchema; }

    public boolean isAsyncMode() { return asyncMode; }
    public void setAsyncMode(boolean asyncMode) { this.asyncMode = asyncMode; }
    public int getTimeoutSeconds() { return timeoutSeconds; }
    public void setTimeoutSeconds(int timeoutSeconds) { this.timeoutSeconds = timeoutSeconds; }
    public String getFallbackStrategy() { return fallbackStrategy; }
    public void setFallbackStrategy(String fallbackStrategy) { this.fallbackStrategy = fallbackStrategy; }
    public String getCallbackEvent() { return callbackEvent; }
    public void setCallbackEvent(String callbackEvent) { this.callbackEvent = callbackEvent; }
}