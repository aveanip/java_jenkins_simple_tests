package tests.simple;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NegativeTests {

    @Test
    void someTest() {
        assertTrue(false);
    }

    @Test
    void someTest1() {
        assertTrue(5<3);
    }

    @Test
    void someTest2() {
        assertTrue(2==3);
    }

    @Test
    void someTest3() {
        assertTrue(10>15);
    }
    }