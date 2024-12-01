package com.example.cleanversion;

import java.util.Objects;

public class ColEdge {
    int u;
    int v;

    public ColEdge(int u, int v) {
        if (u < v) {
            this.u = u;
            this.v = v;
        } else {
            this.u = v;
            this.v = u;
        }
    }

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

    @Override
    public int hashCode() {
        return Objects.hash(u, v);
    }
}

