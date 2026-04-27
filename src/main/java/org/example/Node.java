package org.example;

import java.util.ArrayList;
import java.util.List;

public class Node {

    private int start;
    private int finish;
    private int multiplier;
    private List<Node> children = new ArrayList<>();

    public Node(int start, int finish) {
        this.start = start;
        this.finish = finish;
        this.multiplier = 1;
    }

    public int getStart() {
        return start;
    }

    public int getFinish() {
        return finish;
    }

    public int getMultiplier() {
        return multiplier;
    }

    public List<Node> getChildren() {
        return children;
    }

    public void setMultiplier(int multiplier) {
        this.multiplier = multiplier;
    }

}
