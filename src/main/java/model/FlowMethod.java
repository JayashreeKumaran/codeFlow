package model;

public class FlowMethod {

    public String methodName;
    public FlowGraph graph;

    public FlowMethod(String methodName, FlowGraph graph) {
        this.methodName = methodName;
        this.graph = graph;
    }
}
