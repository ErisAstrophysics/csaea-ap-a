import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;

public class ReadFiles {

    public static void printFirstRecord(String filename) throws IOException {
        // Scanner s = new Scanner(System.in);
        // System.out.print("Enter a name and a score: ");

        Scanner s = new Scanner(new File(filename));

        String name = s.next();
        int score = s.nextInt();

        System.out.println(name + " scored a " + score);

        s.close();
    }

   public static void printAllLines(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        // loop over all the lines; 
        while (s.hasNext()) {
            System.out.println(s.nextLine());
            //if i wanted to print all tokens, i'd use s.next()
        }
        s.close();

    }
    

         /* ===== CHECKPOINT 1: Searching a File =====
     * CHALLENGE:
     * Write fileContains(String filename, String target) that returns true if target
     * appears as a word anywhere in the file.
     * Example: lorem.txt, "dolor"  ->  true      lorem.txt, "cat"  ->  false
     * Tools:   hasNext(), next(), .equals(), boolean flag, close()
     * (Where can you put close() if you return as soon as you find it?)
     */
    public static boolean fileContains(String filename, String target) throws IOException{
        Scanner s = new Scanner(new File(filename));
        boolean found = false;

        while(s.hasNext()) {
            if (s.next().equals(target)) {
                found = true;
            }
        }
        s.close();
        System.out.println(found);
        return found;
    }

    //count all the lines in a file using an accumulator

    public static int countLines(String filename) throws IOException{
        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while (s.hasNext()) {
            s.nextLine(); //read the line and doesn't return anything, moves the cursor
            count++;
        }
        s.close();
        System.out.println(count);
        return count;
    }

    public static int countTokens(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int count  = 0;

        while (s.hasNext()) {
            s.next(); //reads one token at a time then moves the cursor
            count++;
        }
        s.close();
        System.out.println(count);
        return count;
    }

    public static int countTokensLongerThan(String filename, int minLength) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while (s.hasNext()) {
            String token = s.next(); 
            if (token.length() > minLength) {
                count++;
            }
        }
        s.close();
        System.out.println(count);
        return count;
    }

      /* ===== CHECKPOINT 2: Max Tracking =====
     * CHALLENGE:
     * Write topStudent(String filename) that returns the NAME of the highest score.
     * Example: [Ada 92, Grace 88, Alan 75, Katherine 97]  ->  "Katherine"
     * Tools:   next(), nextInt(), max tracking, a variable to remember the best name
     * HINTS: What is the return type you want? 
     * Store name and score in separate variables.
     * check to see if score is greater than current max score. if it is, up date the current max score.
     * also update a name variable, to store the current name of the student with the best score
     * after the while loop, return only the name
     * 
    */
    public static String topStudent(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        String best = "";
        int max = Integer.MIN_VALUE;

        while (s.hasNext()){
            String name = s.next();
            int score = s.nextInt();
            if (score > max) {
                max = score;
                best = name;
            }
        }
        s.close();
        return best;
    }

    public static void printRecords(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));

        while (s.hasNext()){
            String line = s.nextLine(); //store the whole line as one string
            String[] parts = line.split(" "); //splits the line at every space, makes it an array
            
            String name = parts[0]; //grabs the first thing in the array, the name
            int score = Integer.parseInt(parts[1]); //grabs the second thing in the array, the score
            System.out.println(name + " - " + (score + 3) + " with curve.");
        }
        s.close();
    }

    public static ArrayList<Integer> readScores(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        ArrayList<Integer> scores = new ArrayList<Integer>();

        while (s.hasNext()){
            s.next(); //moves the scanner pointer without saving the name
            scores.add(s.nextInt()); //adds the score to the arraylist
        }
        s.close();
        System.out.println(scores);
        return scores;
    }

    public static double averageScore(ArrayList<Integer> scores) {
        int sum = 0;

        for (int score : scores){
            sum += score;
        }

        return (double) sum / scores.size();
    }

      /* ===== CHECKPOINT 3: File to Filtered List =====
     * CHALLENGE:
     * Write passing(String filename, int cutoff) that RETURNS A NEW ArrayList containing every
     * name with a score >= cutoff.
     * Example: grades.txt, 90  ->  [Ada, Katherine]
     * Tools:   hasNext(), next(), nextInt(), building a new list with add(obj)
     */

    public static ArrayList<String> passing(String filename, int cutoff) throws IOException {
        Scanner s = new Scanner(new File(filename));
        ArrayList<String> names = new ArrayList<String>();

        while (s.hasNext()) {
            String name = s.next();
            int grade = s.nextInt();

            if (grade >= cutoff) {
                names.add(name);
            }
        }
        s.close();
        System.out.println(names);
        return names;
    }

    public static double receiptTotal(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        double total = 0.0;

        while (s.hasNext()) {
            String item = s.next();
            double price = s.nextDouble();
            int amount = s.nextInt();
        }
    }




}
