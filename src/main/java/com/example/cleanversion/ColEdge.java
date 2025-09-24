package com.example.cleanversion;

import java.util.Objects;

public class ColEdge {
    int u;
    int v;
    // update the order of the nodes in the edge to make it more easier to generate a new graph without checking both ends of the edge
    public ColEdge(int u, int v) {
        if (u < v) {
            this.u = u;
            this.v = v;
        } else {
            this.u = v;
            this.v = u;
        }
    }
// override equals to check if 2 edges are equal (used for graph generator)
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        ColEdge colEdge = (ColEdge) obj;
        return u == colEdge.u &&
                v == colEdge.v;
    }
    // override the hashcode when used to compare 2 objects of type ColEdge
    @Override
    public int hashCode() {
        return Objects.hash(u, v);
    }
}

