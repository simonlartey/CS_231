/*
file name:      WordCounter.java
Authors:        Ike Lage, Simon Lartey
last modified:  11/12/2024

How to run:     java WordCounter
*/

import java.util.ArrayList;
import java.io.* ;


public class WordCounter {

	private MapSet<String, Integer> wordCounts ;
	private int wordCount ;

	//constructor, where data_structure is either "bst" or "hashmap"
	public WordCounter( String data_structure ) {
		if ( data_structure.equals( "BST" ) ) {
			wordCounts = new BSTMap<String, Integer>() ;
		} else {
			assert data_structure.equals( "HashMap" ) : "Invalid data structure" ;
			wordCounts = new HashMap<String, Integer>() ;
		}
	}

	//given the filename of a text file, read the text file and return an ArrayList list of all the words in the file.
	public ArrayList<String> readWords( String filename ) {

		ArrayList <String> words = new ArrayList<String>() ;

		try {
		  // assign to a variable of type FileReader a new FileReader object, passing filename to the constructor
		  FileReader fr = new FileReader(filename);
		  // assign to a variable of type BufferedReader a new BufferedReader, passing the FileReader variable to the constructor
		  BufferedReader br = new BufferedReader(fr);
		  
		  // assign to a variable of type String line the result of calling the readLine method of your BufferedReader object.
		  String line = br.readLine();
		  // start a while loop that loops while line isn't null
		  while(line != null){
		      // assign to line the result of calling the readLine method of your BufferedReader object.
		  		String [] lineWords = line.split("[ ]+") ;
		  		for ( String word : lineWords ) {
		  			words.add( word );
		  		}
		  		line = br.readLine();
		  }
		  // call the close method of the BufferedReader
		  br.close();

		  this.wordCount = words.size() ;

		  return words ;
		}
		catch(FileNotFoundException ex) {
		  System.out.println("WordCounter.readWords():: unable to open file " + filename );
		}
		catch(IOException ex) {
		  System.out.println("WordCounter.readWords():: error reading file " + filename);
		}

		return null ;
	}

	//given an ArrayList of words, put the words into the map data structure. Return the time taken in ms.
	public double buildMap( ArrayList<String> words ) {

		long startTime = System.currentTimeMillis() ;

		for ( String word : words ) {

			if ( this.wordCounts.containsKey( word ) ) {
				this.wordCounts.put( word , this.wordCounts.get( word ) + 1 );
			} else {
				this.wordCounts.put( word , 1 );
			}
		}

		long totalTime = System.currentTimeMillis() - startTime ;
		return totalTime ;
	}

	//return the total word count from the last time readWords was called.
	public int totalWordCount() {
		return this.wordCount ;
	}

	//return the unique word count
	public int uniqueWordCount() {
		return this.wordCounts.size() ;
	}

	//return the number of times the word occurred in the list of words.
	public int getCount( String word ) {
		Integer count = this.wordCounts.get( word );
		if ( count != null ) {
			return count ;
		}
		return 0 ;
	} 

	// return the frequency of the word in the list of words.
	public int getFrequency( String word ) {
		return this.getCount( word ) / this.totalWordCount() ;
	}

	//clear the map data structure.
	public void clearMap() {
		this.wordCounts.clear() ;
		this.wordCount = 0 ;
	}

	//write a word count file given the current set of words in the data structure.
	public boolean writeWordCount( String filename ) {

		try {
		 	// assign to a variable of type FileReader a new FileReader object, passing filename to the constructor
		 	FileWriter fw = new FileWriter(filename);
			fw.write( Integer.toString( this.totalWordCount() ) + "\n" ) ;
			ArrayList <String> keys = this.wordCounts.keySet() ;
			ArrayList <Integer> values = this.wordCounts.values() ;
			for ( int i = 0 ; i < keys.size() ; i ++  ) {
				fw.write( keys.get( i ) + " - " + Integer.toString( values.get( i ) ) + "\n" );
			}
			fw.close() ;
			return true ;
		}
		catch(FileNotFoundException ex) {
		  System.out.println("WordCounter.readWords():: unable to open file " + filename );
		}
		catch(IOException ex) {
		  System.out.println("WordCounter.readWords():: error reading file " + filename);
		}
		return false ;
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
    ArrayList<String> redditWords = redditBSTCounter.readWords(redditFile);
    double redditBSTTime = redditBSTCounter.buildMap(redditWords);
    redditBSTCounter.writeWordCount("reddit_word_count_BST.txt");
    System.out.println("Total time (BST): " + redditBSTTime + " ms");
    int redditBSTMaxDepth = redditBSTCounter.wordCounts.maxDepth();

    // Initialize WordCounter with HashMap for Reddit dataset
    System.out.println("Analyzing Reddit dataset with HashMap:");
    WordCounter redditHashMapCounter = new WordCounter("HashMap");
    redditHashMapCounter.clearMap();  // Clear any previous map data
    redditHashMapCounter.buildMap(redditWords);
    double redditHashMapTime = redditHashMapCounter.buildMap(redditWords);
    redditHashMapCounter.writeWordCount("reddit_word_count_HashMap.txt");
    System.out.println("Total time (HashMap): " + redditHashMapTime + " ms");
    int redditHashMapMaxDepth = redditHashMapCounter.wordCounts.maxDepth();

    // Initialize WordCounter with BSTMap for Shakespeare dataset
    System.out.println("Analyzing Shakespeare dataset with BSTMap:");
    WordCounter shakespeareBSTCounter = new WordCounter("BST");
    ArrayList<String> shakespeareWords = shakespeareBSTCounter.readWords(shakespeareFile);
    double shakespeareBSTTime = shakespeareBSTCounter.buildMap(shakespeareWords);
    shakespeareBSTCounter.writeWordCount("shakespeare_word_count_BST.txt");
    System.out.println("Total time (BST): " + shakespeareBSTTime + " ms");
    int shakespeareBSTMaxDepth = shakespeareBSTCounter.wordCounts.maxDepth();

    // Initialize WordCounter with HashMap for Shakespeare dataset
    System.out.println("Analyzing Shakespeare dataset with HashMap:");
    WordCounter shakespeareHashMapCounter = new WordCounter("HashMap");
    shakespeareHashMapCounter.clearMap();  // Clear any previous map data
    double shakespeareHashMapTime = shakespeareHashMapCounter.buildMap(shakespeareWords);
    shakespeareHashMapCounter.writeWordCount("shakespeare_word_count_HashMap.txt");
    System.out.println("Total time (HashMap): " + shakespeareHashMapTime + " ms");
    int shakespeareHashMapMaxDepth = shakespeareHashMapCounter.wordCounts.maxDepth();

    // Analysis 1: Extract and print top 10 words
    System.out.println("\nTop 10 words in Reddit (BST):");
    printTopWords(redditBSTCounter, topN);
    
    System.out.println("\nTop 10 words in Shakespeare (BST):");
    printTopWords(shakespeareBSTCounter, topN);

    // Analysis 2: Time table for each dataset and structure
    System.out.println("\nAverage buildMap times (ms):");
    System.out.printf("%-20s %-10s %-10s\n", "Dataset", "BSTMap", "HashMap");
    System.out.printf("%-20s %-10.2f %-10.2f\n", "Reddit", redditBSTTime, redditHashMapTime);
    System.out.printf("%-20s %-10.2f %-10.2f\n", "Shakespeare", shakespeareBSTTime, shakespeareHashMapTime);

    // Analysis 3: maxDepth table for each dataset and structure
    System.out.println("\nmaxDepth of data structures:");
    System.out.printf("%-20s %-10s %-10s\n", "Dataset", "BSTMap", "HashMap");
    System.out.printf("%-20s %-10d %-10d\n", "Reddit", redditBSTMaxDepth, redditHashMapMaxDepth);
    System.out.printf("%-20s %-10d %-10d\n", "Shakespeare", shakespeareBSTMaxDepth, shakespeareHashMapMaxDepth);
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