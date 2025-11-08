package exceptionHandling;

import java.io.FileReader;
import java.io.IOException;

public class CheckedException {
    public static void main(String[] args) {
        try {
            FileReader file = new FileReader("test.txt");
            file.read();
            file.close();
        } catch (IOException e) {  // must handle or declare
            System.out.println("File not found or read error!");
        }
    }
}

// checked exception: compiler forces to handle an exception or inform the calle via throws keyword
// probability of test.txt is not being present is high, thus compiler forces to handle this

// unchecked exception are run time exceptions