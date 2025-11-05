package Utilities;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class InputUtilities {

    Scanner scanner = new Scanner(System.in);
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));


    public String askTheUserForStringInput(String string) {
        System.out.println(string);
        return scanner.nextLine();
    }

    public String askTheUserForStringInput2(String string) throws IOException {
        System.out.println(string);
        return br.readLine();
    }

    //file reader user

    public void readFileFromUser(String string) throws IOException {
        String fileName = askTheUserForStringInput(string);
        try (BufferedReader br2 = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br2.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}


