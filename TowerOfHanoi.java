
import java.util.ArrayList;

/**
 * Tower of Hanoi Lab
 * 
 * The Tower of Hanoi is a classic problem that demonstrates recursion.
 * 
 * Rules:
 * - You have 3 pegs (A, B, C) and n disks of different sizes
 * - All disks start on peg A, sorted by size (largest at bottom)
 * - Goal: Move all disks from peg A to peg C
 * - Only one disk can be moved at a time
 * - A larger disk can never be placed on top of a smaller disk
 * 
 * Recursive solution:
 * To move n disks from source to destination using auxiliary peg:
 *   1. Move n-1 disks from source to auxiliary (using destination as helper)
 *   2. Move the largest disk from source to destination
 *   3. Move n-1 disks from auxiliary to destination (using source as helper)
 * 
 * @author Karan Modi
 */
public class TowerOfHanoi {
    // peg array list variables
    private static ArrayList<Integer> pegA = new ArrayList<>();
    private static ArrayList<Integer> pegB = new ArrayList<>();
    private static ArrayList<Integer> pegC = new ArrayList<>();
    // Part 3: Move counter (you'll add this)
    private static int moveCount = 0;
    
    /**
     * PART 1: Implement the classic Tower of Hanoi solver
     * 
     * Implement this recursive method
     * 
     * Base case: if n == 1, move disk from source to destination
     * Recursive case:
     *   1. Move n-1 disks from source to auxiliary (using destination)
     *   2. Move disk n from source to destination
     *   3. Move n-1 disks from auxiliary to destination (using source)
     * 
     * @param n number of disks to move
     * @param source the source peg (e.g., 'A')
     * @param destination the destination peg (e.g., 'C')
     * @param auxiliary the auxiliary peg (e.g., 'B')
     */
    public static void moveDisks(int n, char source, char destination, char auxiliary) {

        // Implement base case
        if (n == 1){
            moveDisk(source, destination);
        }
        else{
        // Implement recursive case (3 steps)

        moveDisks(n-1, source, auxiliary, destination);

        moveDisk(source, destination);

        moveDisks(n-1, auxiliary, destination, source);
 
        }
        
        
    }
    private static void moveDisk(char origin, char to) { //move disk method

    ArrayList<Integer> addpeg = getPeg(to); // list which gets peg from getPet method
    int removelast = 0; //declaration of var

    if (origin == 'A'){
        removelast = pegA.remove(pegA.size()-1); //removes last index of array list
        addpeg.add(removelast); //adds to from of peg which its going to
    }
    if (origin == 'B'){
        removelast = pegB.remove(pegB.size()-1);
        addpeg.add(removelast);
    }
    if (origin == 'C'){
        removelast = pegC.remove(pegC.size()-1);
        addpeg.add(removelast);
    }


    System.out.println("Move disk " + removelast + " from " + origin + " to " + to);
    displayTowers(); //displays the towers
    }

    private static ArrayList<Integer> getPeg(char peg) {
    // gets the peg for the moveDisk function due to them being arraylist
    if (peg == 'A'){
        return pegA;
    } 
    if (peg == 'B') {
        return pegB;
    }
    if (peg == 'C'){
        return pegC;
    }
        return null; 
}


    /**
     * PART 2: Add visualization
     * 
     * Modify this method to display the state of the towers after each move.
     * 
     * You can represent the towers however you like. Example:
     * A: [3, 2, 1]
     * B: []
     * C: []
     * 
     * Or get creative with ASCII art!
     * 
     * Hint: You'll need to track which disks are on which peg.
     * Consider using ArrayList<Integer> for each peg.
     */
    public static void displayTowers() {
        // Implement tower visualization
        System.out.println("--- Tower State ---");


            System.out.println("A:"+ pegA);
            System.out.println("B:"+ pegB);
            System.out.println("C:"+ pegC);
            moveCount += 1; //adds 1 to movecount
        // Display pegs A, B, C and their disks

    }
    
    /**
     * PART 3: Add move counting and validation
     * 
     * Enhance your solution to:
     * 1. Count total moves
     * 2. Verify the solution uses the minimum number of moves (2^n - 1)
     * 3. Optional: Add validation to ensure no illegal moves
     */
    public static void printStatistics(int n) {
        // Print statistics
        System.out.println("\n=== Statistics ===");
        System.out.println("Number of disks: " + n);
        System.out.println("Total moves: " + moveCount);
        System.out.println("Minimum possible moves: " + ((int)Math.pow(2, n) - 1));
        
        // Verify correctness
        if (moveCount == (int)Math.pow(2, n) - 1) {
            System.out.println("SUCCESS! Optimal solution.");
            System.out.println("All disks successfully moved to C!");
        } else {
            System.out.println("WARNING: Not optimal.");
        }
    }

    public static void main(String[] args) {
        int n = 3; // Start with 3 disks
        
        for (int i = n; i >= 1; i--) {
            pegA.add(i);
        }

        
        System.out.println("Tower of Hanoi - " + n + " disks");
        System.out.println("Moving disks from A to C using B\n");
        
        // Reset move counter
        moveCount = 0;
        
        // Solve the puzzle
        moveDisks(n, 'A', 'C', 'B');
        
        // Display statistics
        printStatistics(n);
        
        // Test with different numbers of disks
        System.out.println("\n\n=== Try with 4 disks ===");
        moveCount = 0;
        n = 4;
        pegA.clear(); //clears array lists to conduct the test again
        pegB.clear();
        pegC.clear();

        for (int i = n; i >= 1; i--) {
            pegA.add(i);
        }

        moveDisks(n, 'A', 'C', 'B');
        printStatistics(n);
    }
}