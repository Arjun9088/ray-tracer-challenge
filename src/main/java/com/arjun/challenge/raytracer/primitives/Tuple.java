package com.arjun.challenge.raytracer.primitives;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Objects;

import static com.arjun.challenge.raytracer.constants.Constants.EPSILON;

@Getter
@Setter
@ToString
public class Tuple {
    private final float x;
    private final float y;
    private final float z;
    private final float type;

    private Tuple(float x, float y, float z, float type) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.type = type;
    }

    public static Tuple vector(float x, float y, float z) {
        return new Tuple(x, y, z, 0);
    }

    public static Tuple point(float x, float y, float z) {
        return new Tuple(x, y, z, 1);
    }

    public static Tuple tuple(float x, float y, float z, float w) {
        return new Tuple(x, y, z, w);
    }

    public boolean isVector() {
        return this.type == 0;
    }

    public boolean isPoint() {
        return this.type == 1;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Tuple other)) return false;
        return floatEquals(this.x, other.x)
                && floatEquals(this.y, other.y)
                && floatEquals(this.z, other.z)
                && floatEquals(this.type, other.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, z, type);
    }

    private boolean componentsAreEqual(Tuple other) {
        return floatEquals(this.x, other.x) && floatEquals(this.y, other.y) && floatEquals(this.z, other.z);
    }

    public boolean floatEquals(float a, float b) {
        return Math.abs(a - b) < EPSILON;
    }

    public Tuple add(Tuple other) {
        return new Tuple(this.x + other.x, this.y + other.y, this.z + other.z, this.type + other.type);
    }

    public Tuple subtract(Tuple other){
        return new Tuple(this.x - other.x, this.y - other.y, this.z - other.z, this.type - other.type);
    }

}
