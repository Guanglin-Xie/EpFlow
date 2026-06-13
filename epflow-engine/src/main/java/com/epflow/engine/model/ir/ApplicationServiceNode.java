package com.epflow.engine.model.ir;

public class ApplicationServiceNode extends AbstractNode {
    private String triggerType; // HTTP / MESSAGE
    private String path;        // 自定义路径，如 /api/refund
    private String method;      // HTTP 方法：POST, GET, PUT, DELETE
    private String inputType;   // 请求体类型名称
    private String outputType;  // 响应体类型名称

    public String getTriggerType() { return triggerType; }
    public void setTriggerType(String triggerType) { this.triggerType = triggerType; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getInputType() { return inputType; }
    public void setInputType(String inputType) { this.inputType = inputType; }

    public String getOutputType() { return outputType; }
    public void setOutputType(String outputType) { this.outputType = outputType; }
}