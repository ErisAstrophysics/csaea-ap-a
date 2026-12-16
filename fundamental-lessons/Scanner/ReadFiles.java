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

      /* ===== CHECKPOINT 3: Max Tracking =====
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
    // public static String topStudent(String filename) throws IOException {
    //     Scanner s = new Scanner(new File(filename));
    //     int count = 0;

    //     while (s.hasNext()){
    //         String token = s.next();
    //         if ()
    //     }
    // }




}
