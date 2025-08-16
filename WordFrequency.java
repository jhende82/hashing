/**
 * Represents a word and how many times it appears in a file.
 * Implements comparable in order to sort the amount of times words appear.
 * @author jhende82@charlotte.edu
 */
public class WordFrequency implements Comparable<WordFrequency> {
    private String word;
    private int count;

    /**
     * Creates a new word frequency object with a word.
     * Initializes count to 1.
     * @param w word to be stored and counted
     */
    public WordFrequency(String w)
    {
        this.word = w;
        this.count = 1;
    }

    /**
     * Gets the word that is stored by the particular object.
     * @return the word
     */
    public String getWord()
    {
        return word;
    }

    /**
     * Gets the aount of time the word appears.
     * @return count
     */
    public int getCount()
    {
        return count;
    }

    /**
     * Increases the count by 1.
     */
    public void increment()
    {
        count++;
    }

    /**
     * Compares this word frequency to another for sorting.
     * Compares lexigraphically, then compares frequency.
     * @param other the other word frequency being comapred
     * @return negative if this word is less then other, 0 if they are equal, 
     * positive if this word is greater then 1
     */
    public int compareTo(WordFrequency other)
    {
        int comparison = word.compareTo(other.getWord());
        if(comparison != 0){
            return comparison;
        }else{
            return Integer.compare(this.getCount(), other.getCount());
        }
    }
}
