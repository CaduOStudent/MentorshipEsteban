import Utilities.InputUtilities;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        InputUtilities utils = new InputUtilities();

        System.out.println("Hello World! Welcome to the mentor \n");
        System.out.println("What is your name?");

        //Scanner
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();

        System.out.println("Nice to meet you "+ name);

        String nameAlt = utils.askTheUserForStringInput("What is your name?");
        System.out.printf("Nice to meet you %s \n", nameAlt);

        //BufferedReader

        System.out.println("What is your second name?");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in)); //Reads the user input
        String name2 = br.readLine();

        System.out.println("Nice to meet you "+ name + " " +  name2);
        System.out.printf("Nice to meet you %s %s \n ", name, name2);


        //File Reader
        try (BufferedReader br2 = new BufferedReader(new FileReader("input.txt"))) {
            String line;
            while ((line = br2.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }

        //Ask user for file
        utils.readFileFromUser("What is the name of the file you want to read?");
        }
    }
