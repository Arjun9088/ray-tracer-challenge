package com.arjun.challenge.raytracer.primitives;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import static com.arjun.challenge.raytracer.constants.Constants.EPSILON;

class TupleTest {

    @Test
    void typeIs1_ShouldCreateAPoint() {
        Tuple point = Tuple.tuple(4.3f, -4.2f, 3.1f, 1.0f);
        Assertions.assertEquals(1, point.getType());
        Assertions.assertEquals(4.3, point.getX(), EPSILON);
        Assertions.assertEquals(-4.2, point.getY(), EPSILON);
        Assertions.assertEquals(3.1, point.getZ(), EPSILON);
        Assertions.assertTrue(point.isPoint());
        Assertions.assertFalse(point.isVector());
    }

    @Test
    void typeIs0_ShouldCreateAVector() {
        Tuple point = Tuple.tuple(4.3f, -4.2f, 3.1f, 0.0f);
        Assertions.assertEquals(0, point.getType(), EPSILON);
        Assertions.assertEquals(4.3, point.getX(), EPSILON);
        Assertions.assertEquals(-4.2, point.getY(), EPSILON);
        Assertions.assertEquals(3.1, point.getZ(), EPSILON);
        Assertions.assertFalse(point.isPoint());
        Assertions.assertTrue(point.isVector());
    }


    @Test
    void testPoint_ShouldCreateAPoint() {
        Tuple point = Tuple.point(4, -4, 3);
        Assertions.assertTrue(point.isPoint());
        Assertions.assertEquals(4, point.getX(), EPSILON);
        Assertions.assertEquals(-4, point.getY(), EPSILON);
        Assertions.assertEquals(3, point.getZ(), EPSILON);
    }

    @Test
    void testVector_ShouldCreateAVector() {
        Tuple point = Tuple.vector(4, -4, 3);
        Assertions.assertTrue(point.isVector());
        Assertions.assertEquals(4, point.getX(), EPSILON);
        Assertions.assertEquals(-4, point.getY(), EPSILON);
        Assertions.assertEquals(3, point.getZ(), EPSILON);
    }

    @Test
    void testAddVectorAndPoint_ShouldReturnNewTupleWithComponentWiseSum(){
        Tuple point = Tuple.point(3, -2, 5);
        Tuple vector = Tuple.vector(-2, 3, 1);
        Tuple sum = point.add(vector);
        Assertions.assertEquals(Tuple.tuple(1, 1, 6, 1), sum);
    }

    @Test
    void testAddPointAndPoint_ShouldReturnInvalidResult(){
        Tuple point = Tuple.point(3, -2, 5);
        Tuple vector = Tuple.vector(-2, 3, 1);
        Tuple sum = point.add(vector);
        Assertions.assertFalse(sum.isPoint());
        Assertions.assertFalse(sum.isVector());
    }

    @Test
    void testSubtractPointFromPoint_ShouldReturnVector(){
        Tuple point1 = Tuple.point(3, 2, 1);
        Tuple point2 = Tuple.point(5, 6, 7);
        Assertions.assertEquals(Tuple.vector(-2, -4, -6), point1.subtract(point2));
    }

}
