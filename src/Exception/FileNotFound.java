package Exception;

import java.io.File;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

public class FileNotFound {
    public static void main(String[] args) throws IOException {
        try {
            File f = new File("D:\\Yuva.txt"); 
            FileReader fr = new FileReader(f); 
            int temp = 0;

            while ((temp = fr.read()) != -1) { 
                System.out.print((char) temp); 

            } 
        } 
            catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } 
       
    }
}

