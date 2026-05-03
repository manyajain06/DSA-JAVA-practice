import java.util.Scanner;
import java.util.Random;

public class Game {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        String user;
        String comp;

        System.out.println("Type stone, paper or scissors:");
        user = sc.nextLine();

        int num = r.nextInt(3);

        if (num == 0) {
            comp = "stone";
        } else if (num == 1) {
            comp = "paper";
        } else {
            comp = "scissors";
        }

        System.out.println("Computer: " + comp);

        if (user.equals(comp)) {
            System.out.println("Draw");
        } 
        else if (user.equals("stone") && comp.equals("scissors")) {
            System.out.println("You win");
        } 
        else if (user.equals("paper") && comp.equals("stone")) {
            System.out.println("You win");
        } 
        else if (user.equals("scissors") && comp.equals("paper")) {
            System.out.println("You win");
        } 
        else {
            System.out.println("You lose");
        }

        sc.close();
    }
}