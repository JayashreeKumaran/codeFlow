package model;

import java.util.HashMap;
import java.util.Map;

public class FlowNode {

    public String id;
    public NodeType type;
    public String label;

    public Map<String, Object> meta = new HashMap<>();

    public FlowNode(String id, NodeType type, String label) {
        this.id = id;
        this.type = type;
        this.label = label;
    }
}
