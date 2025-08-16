import java.util.*;

/**
 * Used to store all the word frequncies in a hashmap.
 * @author jhende82@charlotte.edu
 */
public class HashDocument {
    private String title;
    private HashMap<String, WordFrequency> table;
    private int wordCount;

    /**
     * Constructor to create a new hashamp with a title and content.
     * Processes what is given to add to the map.
     * @param t title of the hashmap
     * @param c content that will be added into the hashmap
     */
    public HashDocument(String t, String c)
    {
        this.title = t;
        this.table = new HashMap<>();
        this.wordCount = 0;
        processWords(c);
    }

    /**
     * Gets the title of the hash document.
     * @return title of hash document
     */
    public String getTitle()
    {
        return title;
    }

    /**
     * Breaks up content into words, skipping punctuations
     * and keeping only words that have more than 3 characters.
     * @param content - all the text from a file to be processed
     */
    private void processWords(String content) {
        // Use regular expression to pick up words only
        String[] words = content.split("\\W+");
        for (String word : words) {
            // and process only words longer than 3 characters
            if (word.length() > 3) {
                addWord(word.toLowerCase());
            }
        }
    }

    /**
     * Gets teh amount of times a word appears.
     * @param w word to find amount of times it appears
     * @return amount of times w appears
     * @throws NullPointerException if w points to null
     */
    public int frequency(String w) {
        if(w == null){
            throw new NullPointerException("Word must not be null");
        }
        WordFrequency temp = table.get(w.toLowerCase());
        if(temp == null){
            return 0;
        }
        return temp.getCount();
    }

    /**
     * Adds a word to the hashmap and increases count.
     * @param w word to be added to map
     */
    public void addWord(String w) {
        if(table.containsKey(w.toLowerCase())){
            table.get(w.toLowerCase()).increment();
        }else{
            table.put(w.toLowerCase(), new WordFrequency(w.toLowerCase()));
        }
        wordCount++;
    }

    /**
     * Chekcs to see if w is in the hashmap.
     * @param w word you want to check 
     * @return true if word is in the map, false if not
     */
    public boolean contains(String w) {
        return table.containsKey(w.toLowerCase());
    }

    /**
     * Gets the number of distinct words in the map.
     * @return number of distinct words
     */
    public int numUniqueWordsInTable() {
        return table.size();
    }

    /**
     * Returns the amount of words in the map, including duplicates.
     * @return number of words in map
     */
    public int totalNumOfWords() {
        return wordCount;
    }

    /**
     * Checks map for the word with teh most amount of appearances in content.
     * @return word with most appearances
     */
    public String mostCommonWord() {
        String temp = null;
        int max = 0;
        for(WordFrequency w : table.values()){
            if(w.getCount() > max){
                max = w.getCount();
                temp = w.getWord();
            }
        }
        return temp;
    }

    /**
     * Finds the frequency the word appears.
     * Is found by dividing frequency by wordCount.
     * @param w word you want to find frequency of
     * @return frequency of term
     */
    public double termFrequency(String w) {
        int freq = frequency(w);
        if(wordCount == 0){
            return 0.0;
        }
        return (double) freq/wordCount;
    }

}
