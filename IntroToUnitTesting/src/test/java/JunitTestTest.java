
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;


public class JunitTestTest {

    private JunitTest junitTest;

    @Before
    public void setUp() {
        junitTest = new JunitTest();
    }

    @Test
    public void testAddScenario1() {
        int sum = junitTest.add(1, 2);
        Assert.assertEquals(3, sum);
    }

    @Test
    public void testAddScenario2() {
        int sum = junitTest.add(2, 2);
        Assert.assertNotEquals(3, sum);
    }

    @Test
    public void testConvertUpperCase() {
        String str = junitTest.convertUpperCase("deepak");
        Assert.assertEquals("DEEPAK", str);
    }

    @Test
    public void testCompare() {
        boolean value = junitTest.compare("deepak", "deepak");
        Assert.assertTrue(value);
    }

}