package model;

public class FlowEdge {

    public String from;
    public String to;

    public String label;

    public FlowEdge(String from, String to) {
        this.from = from;
        this.to = to;
    }

    public FlowEdge(String from, String to, String label) {
        this.from = from;
        this.to = to;
        this.label = label;
    }
}
