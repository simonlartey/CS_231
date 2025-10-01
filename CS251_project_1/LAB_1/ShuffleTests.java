import java.util.ArrayList;

public class ShuffleTests {

    public static void shuffleTestsLab() {
        // Set up
        ArrayList<Integer> originalList = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            originalList.add(i);
        }

        // Test dumbShuffle
        ArrayList<Integer> shuffledList = DumbShuffle.dumbShuffle(originalList);
        System.out.println("Original List: " + originalList);
        System.out.println("Shuffled List: " + shuffledList);

        // Verify and Test for dumbShuffle
        assert !originalList.equals(shuffledList) : "dumbShuffle failed, lists are equal!";

        // Test noShuffle
        ArrayList<Integer> copiedList = DumbShuffle.noShuffle(originalList);
        System.out.println("Original List: " + originalList);
        System.out.println("Copied List: " + copiedList);

        // Verify and Test for noShuffle
        assert originalList.equals(copiedList) : "noShuffle failed, lists are not equal!";

        // Print that your tests have all passed!
        System.out.println("All tests passed!");
    }

    public static void main(String[] args) {
        shuffleTestsLab();
    }
}
