import org.junit.*;
import static org.junit.Assert.*;

/**
 * Test class for HashDocument.
 * @author jhende82@charlotte.edu
 */
public class HashDocumentTest {
    // Object to be tested
    private HashDocument runner;

    /**
     * setup() method, runs before each test method below.
     * Use this method to recreate the objects needed for
     * testing your class.
     */
    @Before
    public void setup() {
        runner = new HashDocument("Gettysburg",
        "Four score and seven years ago our fathers brought forth, upon this continent," + 
        "a new nation," +
        "conceived in liberty, and dedicated to the proposition that" + 
        "\"all men are created equal.\"\"\n" +
        "Now we are engaged in a great civil war, testing whether that nation," +
        "or any nation so conceived," + 
        "and so dedicated, can long endure. We are met on a great battle field of" +
        "that war. We have come to dedicate a portion of it," + 
        "as a final resting place for those who died here, that the nation might live." + 
        "This we may, in all propriety do." +
        "But, in a larger sense, we can not dedicate -- we can not consecrate --" + 
        "we can not hallow, this ground -- The brave men," +
        "living and dead, who struggled here, have hallowed it," + 
        "far above our poor power to add or detract. The world will little note," + 
        "nor long remember what we say here; while it can never" + 
        "forget what they did here.\n" +
        "It is rather for us, the living, to stand here, we here be" + 
        "dedicated to the great task remaining before us -- that,"  +
        "from these honored dead we take increased devotion to that" + 
        "cause for which they here, gave the last full measure of devotion --" +
        "that we here highly resolve these dead shall not have died in vain;" +
        "that the nation, shall have a new birth of freedom," + 
        "and that government of the people by the people for the people," +
        "shall not perish from the earth.\n");
    }

    /**
     * Test to see if hash document is created correctly.
     */
    @Test
    public void testConstructor(){
        assertEquals("Gettysburg", runner.getTitle());
    }

    /**
     * Test the frequency method.
     */
    @Test
    public void testFrequency(){
        assertEquals(5, runner.frequency("nation"));
    }

    /**
     * Test that the proper exception throws for frequency method.
     */
    @Test(expected = NullPointerException.class)
    public void testFrequencyNull(){
        runner.frequency(null);
    }

    /**
     * Test the add word method to make sure it adds a word correctly.
     */
    @Test
    public void testAddWord(){
        runner.addWord("nation");
        assertEquals(6, runner.frequency("nation"));
    }

    /**
     * Test the contains method words properly.
     */
    @Test
    public void testContains(){
        assertTrue(runner.contains("nation"));
        assertFalse(runner.contains("banana"));
    }


    /**
     * Test total number of unique words in table function.
     */
    @Test
    public void testNumUniqueWordInTable(){
        assertEquals(92, runner.numUniqueWordsInTable());
    }

    /**
     * Test the total num of words function.
     */
    @Test
    public void testTotalNumOfWords(){
        assertEquals(133, runner.totalNumOfWords());
    }

    /**
     * Test most common word method.
     */
    @Test
    public void testMostCommonWord(){
        assertEquals("here", runner.mostCommonWord());
    }


    /**
     * Test term frequency method.
     */
    @Test
    public void testTermFrequency(){
        assertEquals(.03759398496240601, runner.termFrequency("nation"), .0001);
        assertEquals(0.0, runner.termFrequency("banana"), .0001);
        HashDocument doc = new HashDocument("Empty", "empty");
        assertEquals(0.0, doc.termFrequency("banana"), .0001);
    }


}
