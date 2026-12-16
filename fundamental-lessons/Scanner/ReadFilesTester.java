import java.io.IOException;

public class ReadFilesTester{
    public static void main(String[] args) throws IOException{

        ReadFiles.printFirstRecord("grades.txt");
        ReadFiles.printAllLines("grades.txt");
        ReadFiles.fileContains("lorem.txt", "laurel");
        ReadFiles.countLines("grades.txt");
        ReadFiles.countTokens("grades.txt");
        ReadFiles.countTokens("lorem.txt");
        ReadFiles.countTokensLongerThan("lorem.txt", 5);

    }
}