package tests.simple;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PositiveTests {

    @Test
    void someTest() {
        assertTrue(5==5);
    }

    @Test
    void someTest1() {
        assertTrue(150>100);
    }

    @Test
    void someTest2() {
        assertTrue(10+1 ==11);
    }

    @Test
    void someTest3() {
        assertEquals(4,2+2);
    }
    }