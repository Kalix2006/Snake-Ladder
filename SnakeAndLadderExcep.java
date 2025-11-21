import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

class Board {
    public int checkPosition(int position) {
        switch (position) {
            case 4:  return 14;  
            case 9:  return 31;  
            case 17: return 7;   
            case 20: return 38;  
            case 28: return 84;  
            case 40: return 59;  
            case 51: return 67;  
            case 54: return 34;  
            case 62: return 19;  
            case 63: return 81;  
            case 64: return 60;  
            case 71: return 91;  
            case 87: return 24;  
            case 93: return 73;  
            case 95: return 75;  
            case 99: return 78;  
            default: return position;
        }
    }
}

class Player {
    private int position = 0;

    public int getPosition() {
        return position;
    }

    public void move(int steps) {
        position += steps;
    }

    public void setPosition(int pos) {
        position = pos;
    }
}

class Dice {
    private Random random = new Random();

    public int roll() {
        return random.nextInt(6) + 1;
    }
}

public class SnakeAndLadderExcep {
    public static void main(String[] args) {
        Board board = new Board();
        Player player = new Player();
        Dice dice = new Dice();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Snake and Ladder Game!");
        System.out.println("You start at position 0. Reach 100 to win.");
        System.out.println("Press 1 and hit enter to roll the dice, or 0 to quit.");

        boolean quit = false;

        while (player.getPosition() < 100 && !quit) {
            int choice = -1;

            while (true) {
                System.out.print("Your choice (1 = roll, 0 = quit): ");
                try {
                    choice = scanner.nextInt();
                    if (choice == 0 || choice == 1) {
                        break;
                    } else {
                        System.out.println("Please enter only 1 or 0.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number (1 or 0).");
                    scanner.nextLine(); 
                }
            }

            if (choice == 0) {
                quit = true;
                break;
            }

            int diceRoll = dice.roll();
            System.out.println("You rolled a " + diceRoll);

            int newPosition = player.getPosition() + diceRoll;

            if (newPosition > 100) {
                System.out.println("Roll exceeds 100, you stay at position " + player.getPosition());
            } else {
                player.setPosition(newPosition);
                System.out.println("You moved to position " + player.getPosition());

                int checkedPosition = board.checkPosition(player.getPosition());
                if (checkedPosition != player.getPosition()) {
                    if (checkedPosition > player.getPosition()) {
                        System.out.println("Ladder! Climb up to " + checkedPosition);
                    } else {
                        System.out.println("Snake! Slide down to " + checkedPosition);
                    }
                    player.setPosition(checkedPosition);
                }
            }
            System.out.println();
        }

        if (player.getPosition() >= 100) {
            System.out.println("Congratulations! You reached 100 and won the game!");
        } else {
            System.out.println("Game over. You quit at position " + player.getPosition());
        }

        scanner.close();
    }
}
