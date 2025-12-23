package model;

import java.util.ArrayList;
import java.util.List;

public class FlowClass {
    public String className;
    public List<FlowMethod> methods = new ArrayList<>();

    public FlowClass(String className) {
        this.className = className;
    }
}
