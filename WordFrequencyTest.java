import org.junit.*;
import static org.junit.Assert.*;

/**
 * Test class used to test WordFrequency class.
 * @author jhende82@charlotte.edu
 */
public class WordFrequencyTest {
    // Object to be tested
    private WordFrequency runner;

    /**
     * setup() method, runs before each test method below.
     * Use this method to recreate the objects needed for
     * testing your class.
     */
    @Before
    public void setup() {
        runner = new WordFrequency("Hello");
    }

    /**
     * Test the constructor of word frequency class.
     */
    @Test
    public void createNewWordFrequency(){
        assertEquals("Hello", runner.getWord());
        assertEquals(1, runner.getCount());
    }

    /**
     * Test to see if increment method works.
     */
    @Test
    public void testIncrement(){
        runner.increment();
        assertEquals(2, runner.getCount());
    }

    /**
     * Test the compareTo function.
     */
    @Test
    public void testCompare(){
        WordFrequency comparison = new WordFrequency("Goodbye");
        assertTrue(runner.compareTo(comparison) > 0);
        assertTrue(comparison.compareTo(runner) < 0);
        comparison = new WordFrequency("Hello");
        assertEquals(0, runner.compareTo(comparison));
    }


}
