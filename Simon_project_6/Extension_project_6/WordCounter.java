/*
file name:      WordCounter.java
Authors:        Ike Lage
last modified:  10/21/2023

How to run:     java WordCounter
*/

import java.util.ArrayList;
import java.io.* ;

public class WordCounter {

	private MapSet<String, Integer> wordCounts;
	private int wordCount;

	// Constructor, where data_structure is either "bst", "hashmap", or "avl"
	public WordCounter(String data_structure) {
		if (data_structure.equalsIgnoreCase("BST")) {
			wordCounts = new BSTMap<String, Integer>();
		} else if (data_structure.equalsIgnoreCase("HashMap")) {
			wordCounts = new HashMap<String, Integer>();
		} else if (data_structure.equalsIgnoreCase("AVL")) {
			wordCounts = new AVLMap<String, Integer>(); // Initialize with AVLMap
		} else {
			throw new IllegalArgumentException("Invalid data structure type. Choose 'BST', 'HashMap', or 'AVL'.");
		}
	}

	// Read words from a file into an ArrayList
	public ArrayList<String> readWords(String filename) {
		ArrayList<String> words = new ArrayList<>();

		try {
			FileReader fr = new FileReader(filename);
			BufferedReader br = new BufferedReader(fr);

			String line = br.readLine();
			while (line != null) {
				String[] lineWords = line.split("[ ]+");
				for (String word : lineWords) {
					words.add(word);
				}
				line = br.readLine();
			}
			br.close();

			this.wordCount = words.size();
			return words;
		} catch (FileNotFoundException ex) {
			System.out.println("WordCounter.readWords():: unable to open file " + filename);
		} catch (IOException ex) {
			System.out.println("WordCounter.readWords():: error reading file " + filename);
		}
		return null;
	}

	// Build the map with words from the ArrayList, and return time taken in ms
	public double buildMap(ArrayList<String> words) {
		long startTime = System.currentTimeMillis();

		for (String word : words) {
			if (this.wordCounts.containsKey(word)) {
				this.wordCounts.put(word, this.wordCounts.get(word) + 1);
			} else {
				this.wordCounts.put(word, 1);
			}
		}

		return System.currentTimeMillis() - startTime;
	}

	// Return total word count from the last time readWords was called
	public int totalWordCount() {
		return this.wordCount;
	}

	// Return unique word count
	public int uniqueWordCount() {
		return this.wordCounts.size();
	}

	// Return the count of a specific word
	public int getCount(String word) {
		Integer count = this.wordCounts.get(word);
		return (count != null) ? count : 0;
	}

	// Return the frequency of a word as a proportion of total words
	public double getFrequency(String word) {
		return (double) getCount(word) / totalWordCount();
	}

	// Clear the map data structure
	public void clearMap() {
		this.wordCounts.clear();
		this.wordCount = 0;
	}

	// Write a word count file given the current set of words in the map
	public boolean writeWordCount(String filename) {
		try {
			FileWriter fw = new FileWriter(filename);
			fw.write(this.totalWordCount() + "\n");
			ArrayList<String> keys = this.wordCounts.keySet();
			ArrayList<Integer> values = this.wordCounts.values();
			for (int i = 0; i < keys.size(); i++) {
				fw.write(keys.get(i) + " - " + values.get(i) + "\n");
			}
			fw.close();
			return true;
		} catch (IOException ex) {
			System.out.println("WordCounter.writeWordCount():: error writing file " + filename);
		}
		return false;
	}

	public static void main(String[] args) {
		// File paths for Reddit and Shakespeare datasets
		String redditFile = "CLEANED_reddit_comments_2015.txt";
		String shakespeareFile = "CLEANED_shakespeare.txt";

		// Number of top words to analyze
		int topN = 10;

		// Initialize WordCounter with BSTMap for Reddit dataset
		System.out.println("Analyzing Reddit dataset with BSTMap:");
		WordCounter redditBSTCounter = new WordCounter("BST");
		ArrayList<String> redditWords = redditBSTCounter.readWords(redditFile);   // Read words from file
		double redditBSTTime = redditBSTCounter.buildMap(redditWords);            // Build map and get time taken
		redditBSTCounter.writeWordCount("reddit_word_count_BST.txt");    // Write results to file
		System.out.println("Total time (BST): " + redditBSTTime + " ms");
		int redditBSTMaxDepth = redditBSTCounter.wordCounts.maxDepth();            // Get max depth of BSTMap

		// Initialize WordCounter with HashMap for Reddit dataset
		System.out.println("Analyzing Reddit dataset with HashMap:");
		WordCounter redditHashMapCounter = new WordCounter("HashMap");
		redditHashMapCounter.clearMap();         // Clear map before use
		double redditHashMapTime = redditHashMapCounter.buildMap(redditWords);          // Build map and get time taken
		redditHashMapCounter.writeWordCount("reddit_word_count_HashMap.txt");    // Write results to file
		System.out.println("Total time (HashMap): " + redditHashMapTime + " ms");
		int redditHashMapMaxDepth = redditHashMapCounter.wordCounts.maxDepth();            // Get max depth of HashMap

		// Initialize WordCounter with AVLMap for Reddit dataset
		System.out.println("Analyzing Reddit dataset with AVLMap:");
		WordCounter redditAVLCounter = new WordCounter("AVL");
		redditAVLCounter.clearMap();     // Clear map before use
		double redditAVLTime = redditAVLCounter.buildMap(redditWords);         // Build map and get time taken
		redditAVLCounter.writeWordCount("reddit_word_count_AVL.txt");    // Write results to file
		System.out.println("Total time (AVL): " + redditAVLTime + " ms");
		int redditAVLMaxDepth = redditAVLCounter.wordCounts.maxDepth();            // Get max depth of AVLMap

		// Initialize WordCounter with BSTMap for Shakespeare dataset
		System.out.println("Analyzing Shakespeare dataset with BSTMap:");
		WordCounter shakespeareBSTCounter = new WordCounter("BST");
		ArrayList<String> shakespeareWords = shakespeareBSTCounter.readWords(shakespeareFile);    // Read words from file
		double shakespeareBSTTime = shakespeareBSTCounter.buildMap(shakespeareWords);            // Build map and get time taken
		shakespeareBSTCounter.writeWordCount("shakespeare_word_count_BST.txt");         // Write results to file
		System.out.println("Total time (BST): " + shakespeareBSTTime + " ms");
		int shakespeareBSTMaxDepth = shakespeareBSTCounter.wordCounts.maxDepth();              // Get max depth of BSTMap

		// Initialize WordCounter with HashMap for Shakespeare dataset
		System.out.println("Analyzing Shakespeare dataset with HashMap:");
		WordCounter shakespeareHashMapCounter = new WordCounter("HashMap");
		shakespeareHashMapCounter.clearMap();    // Clear map before use
		double shakespeareHashMapTime = shakespeareHashMapCounter.buildMap(shakespeareWords);
		shakespeareHashMapCounter.writeWordCount("shakespeare_word_count_HashMap.txt");
		System.out.println("Total time (HashMap): " + shakespeareHashMapTime + " ms");
		int shakespeareHashMapMaxDepth = shakespeareHashMapCounter.wordCounts.maxDepth();

		// Initialize WordCounter with AVLMap for Shakespeare dataset
		System.out.println("Analyzing Shakespeare dataset with AVLMap:");
		WordCounter shakespeareAVLCounter = new WordCounter("AVL");
		shakespeareAVLCounter.clearMap();      // Clear map before use
		double shakespeareAVLTime = shakespeareAVLCounter.buildMap(shakespeareWords);
		shakespeareAVLCounter.writeWordCount("shakespeare_word_count_AVL.txt");
		System.out.println("Total time (AVL): " + shakespeareAVLTime + " ms");
		int shakespeareAVLMaxDepth = shakespeareAVLCounter.wordCounts.maxDepth();

		// Analysis 1: Extract and print top 10 words
		System.out.println("\nTop 10 words in Reddit (BST):");
		printTopWords(redditBSTCounter, topN);
		System.out.println("\nTop 10 words in Shakespeare (BST):");
		printTopWords(shakespeareBSTCounter, topN);

		// Analysis 2: Average buildMap times for each data structure
		System.out.println("\nAverage buildMap times (ms):");
		System.out.printf("%-20s %-10s %-10s %-10s\n", "Dataset", "BSTMap", "HashMap", "AVLMap");
		System.out.printf("%-20s %-10.2f %-10.2f %-10.2f\n", "Reddit", redditBSTTime, redditHashMapTime, redditAVLTime);
		System.out.printf("%-20s %-10.2f %-10.2f %-10.2f\n", "Shakespeare", shakespeareBSTTime, shakespeareHashMapTime, shakespeareAVLTime);

		// Analysis 3: maxDepth for each data structure
		System.out.println("\nmaxDepth of data structures:");
		System.out.printf("%-20s %-10s %-10s %-10s\n", "Dataset", "BSTMap", "HashMap", "AVLMap");
		System.out.printf("%-20s %-10d %-10d %-10d\n", "Reddit", redditBSTMaxDepth, redditHashMapMaxDepth, redditAVLMaxDepth);
		System.out.printf("%-20s %-10d %-10d %-10d\n", "Shakespeare", shakespeareBSTMaxDepth, shakespeareHashMapMaxDepth, shakespeareAVLMaxDepth);
	}

	// Helper method to print the top N words by frequency
	private static void printTopWords(WordCounter counter, int n) {
		ArrayList<MapSet.KeyValuePair<String, Integer>> entries = counter.wordCounts.entrySet();
		entries.sort((a, b) -> b.getValue().compareTo(a.getValue()));  // Sort by frequency (descending)
		for (int i = 0; i < Math.min(n, entries.size()); i++) {
			MapSet.KeyValuePair<String, Integer> entry = entries.get(i);
			System.out.printf("%-10s %d\n", entry.getKey(), entry.getValue());
		}
	}
}
