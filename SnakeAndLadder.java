import java.util.Random;
import java.util.Scanner;

public class SnakeAndLadder {
    public static void main(String[] args) {
        int position = 0;
        int dice, newPosition;
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Welcome to Snake and Ladder Game!");
        System.out.println("You start at position 0. Reach 100 to win.");

        while (position < 100) {
            System.out.print("Press enter to roll the dice...");
            scanner.nextLine();

            dice = random.nextInt(6) + 1;  
            System.out.println("You rolled a " + dice);

            newPosition = position + dice;

            if (newPosition > 100) {
                System.out.println("Roll exceeds 100, stay at position " + position);
            } else {
                position = newPosition;
                System.out.println("Moved to position " + position);

                
                switch (position) {
                    case 4: 
                        position = 14;
                        System.out.println("Ladder! Climb up to 14");
                        break;
                    case 9:
                        position = 31;
                        System.out.println("Ladder! Climb up to 31");
                        break;
                    case 17:
                        position = 7;
                        System.out.println("Snake! Slide down to 7");
                        break;
                    case 20:
                        position = 38;
                        System.out.println("Ladder! Climb up to 38");
                        break;
                    case 28:
                        position = 84;
                        System.out.println("Ladder! Climb up to 84");
                        break;
                    case 40:
                        position = 59;
                        System.out.println("Ladder! Climb up to 59");
                        break;
                    case 51:
                        position = 67;
                        System.out.println("Ladder! Climb up to 67");
                        break;
                    case 54:
                        position = 34;
                        System.out.println("Snake! Slide down to 34");
                        break;
                    case 62:
                        position = 19;
                        System.out.println("Snake! Slide down to 19");
                        break;
                    case 63:
                        position = 81;
                        System.out.println("Ladder! Climb up to 81");
                        break;
                    case 64:
                        position = 60;
                        System.out.println("Snake! Slide down to 60");
                        break;
                    case 71:
                        position = 91;
                        System.out.println("Ladder! Climb up to 91");
                        break;
                    case 87:
                        position = 24;
                        System.out.println("Snake! Slide down to 24");
                        break;
                    case 93:
                        position = 73;
                        System.out.println("Snake! Slide down to 73");
                        break;
                    case 95:
                        position = 75;
                        System.out.println("Snake! Slide down to 75");
                        break;
                    case 99:
                        position = 78;
                        System.out.println("Snake! Slide down to 78");
                        break;
                }
            }
            System.out.println();
        }

        System.out.println("Congratulations! You reached 100 and won the game!");
        scanner.close();
    }
}
