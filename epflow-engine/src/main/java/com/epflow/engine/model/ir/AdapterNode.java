package com.epflow.engine.model.ir;

public class AdapterNode extends AbstractNode {
    private String externalSystem;
    private String protocol;

    public String getExternalSystem() { return externalSystem; }
    public void setExternalSystem(String externalSystem) { this.externalSystem = externalSystem; }

    public String getProtocol() { return protocol; }
    public void setProtocol(String protocol) { this.protocol = protocol; }
}