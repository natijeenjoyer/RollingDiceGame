import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    static int result, score = 0;
    public static void main(String[] args) {
        System.out.print("How many dices you want to roll? => ");
        int numOfDices = scanner.nextInt();

        if(numOfDices < 0){
            System.out.println("Invalid input.");
        }
        else{
            roll(numOfDices);
        }

        System.out.printf("Your score is: %d \n", score);

        scanner.close();
    }

    static void roll(int numOfDices){
        for(int i = 0; i < numOfDices; i++){
            result = random.nextInt(1,7);
            System.out.printf("You rolled: %d \n", result);
            pattern(result);
            score += result;
        }
    }

    static void pattern(int result){
        switch(result){
            case 1 -> System.out.println("""
                 -------
                |       |
                |   ●   |
                |       |
                 -------
            """);
            case 2 -> System.out.println("""
                 -------
                | ●     |
                |       |
                |     ● |
                 -------
            """);
            case 3 -> System.out.println("""
                 -------
                | ●     |
                |   ●   |
                |     ● |
                 -------
            """);
            case 4 -> System.out.println("""
                 -------
                | ●   ● |
                |       |
                | ●   ● |
                 -------
            """);
            case 5 -> System.out.println("""
                 -------
                | ●   ● |
                |   ●   |
                | ●   ● |
                 -------
            """);
            case 6 -> System.out.println("""
                 -------
                | ●   ● |
                | ●   ● |
                | ●   ● |
                 -------
            """);
        }
    }
    
}
