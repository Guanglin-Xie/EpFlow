package com.epflow.engine.model.ir;

import java.util.ArrayList;
import java.util.List;

public class RepositoryNode extends AbstractNode {
    private String aggregateRoot;
    private List<String> customQueries = new ArrayList<>();

    public String getAggregateRoot() { return aggregateRoot; }
    public void setAggregateRoot(String aggregateRoot) { this.aggregateRoot = aggregateRoot; }

    public List<String> getCustomQueries() { return customQueries; }
    public void setCustomQueries(List<String> customQueries) { this.customQueries = customQueries; }
}