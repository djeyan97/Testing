import static org.junit.Assert.*;

import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class DemoTest {
    // -------- helper to run main with fake input and capture output --------
    private String runMainWithInput(String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        java.io.InputStream oldIn = System.in;
        try {
            System.setIn(in);
            System.setOut(new PrintStream(out));
            Demo.main(new String[0]);
        } finally {
            System.setOut(oldOut);
            System.setIn(oldIn);
        }
        return out.toString();
    }

    // ---------------- isTriangle: true cases (permutations) ----------------
    @Test
    public void tri_3_4_5_true() {
        assertTrue(Demo.isTriangle(3, 4, 5));
    }

    @Test
    public void tri_4_5_3_true() {
        assertTrue(Demo.isTriangle(4, 5, 3));
    }

    @Test
    public void tri_5_3_4_true() {
        assertTrue(Demo.isTriangle(5, 3, 4));
    }

    @Test
    public void tri_5_12_13_true() {
        assertTrue(Demo.isTriangle(5, 12, 13));
    }

    @Test
    public void tri_12_13_5_true() {
        assertTrue(Demo.isTriangle(12, 13, 5));
    }

    // Additional valid triangles
    @Test
    public void tri_equilateral_true() {
        assertTrue(Demo.isTriangle(5, 5, 5));
    }

    @Test
    public void tri_isosceles_true() {
        assertTrue(Demo.isTriangle(2, 2, 3));
    }

    // --------------- isTriangle: false and boundary cases ------------------
    @Test
    public void degenerate_equality_1_2_3_false() {
        assertFalse(Demo.isTriangle(1, 2, 3));
    }

    @Test
    public void degenerate_equality_2_3_5_false() {
        assertFalse(Demo.isTriangle(2, 3, 5));
    }

    @Test
    public void equality_2_2_4_false() {
        assertFalse(Demo.isTriangle(2, 2, 4));
    }

    @Test
    public void zero_side_false() {
        assertFalse(Demo.isTriangle(0, 4, 5));
    }

    @Test
    public void negative_side_false() {
        assertFalse(Demo.isTriangle(-3, 4, 5));
    }

    @Test
    public void large_gap_false() {
        assertFalse(Demo.isTriangle(1, 10, 12));
    }

    // ----------------------- main(): console behavior ----------------------
    @Test
    public void main_prints_triangle_for_3_4_5() {
        String out = runMainWithInput("3\n4\n5\n");
        assertTrue(out.contains("This is a triangle."));
    }

    @Test
    public void main_prints_not_triangle_for_1_2_3() {
        String out = runMainWithInput("1\n2\n3\n");
        assertTrue(out.contains("This is not a triangle."));
    }
}