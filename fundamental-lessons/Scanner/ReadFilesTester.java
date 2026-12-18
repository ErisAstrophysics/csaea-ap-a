import java.io.IOException;
import java.util.ArrayList;

public class ReadFilesTester{
    public static void main(String[] args) throws IOException{

        ReadFiles.printFirstRecord("grades.txt");
        ReadFiles.printAllLines("grades.txt");
        ReadFiles.fileContains("lorem.txt", "laurel");
        ReadFiles.countLines("grades.txt");
        ReadFiles.countTokens("grades.txt");
        ReadFiles.countTokens("lorem.txt");
        ReadFiles.countTokensLongerThan("lorem.txt", 5);
        ReadFiles.printRecords("grades.txt");

        ArrayList<Integer> scores = ReadFiles.readScores("grades.txt");
        ReadFiles.readScores("grades.txt");

        ReadFiles.averageScore(scores);
        ReadFiles.passing("grades.txt", 85);

    }
}