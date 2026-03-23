//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.Random;
void main() {
    Scanner in = new Scanner(System.in);
    Random rnd = new Random();
    String repeat = "";


    do
    {
        int die1 = rnd.nextInt(6) + 1;
        int die2 = rnd.nextInt(6) + 1;
        int crapsRoll = die1 + die2;
        int point = crapsRoll;
        boolean done = false;
        System.out.println("Dice One rolled a " + die1 + " and Dice Two rolled a " + die2);
        System.out.println("The sum of the dice rolled is: " + crapsRoll);
        if (crapsRoll == 2 || crapsRoll == 3 || crapsRoll == 12)
        {
            System.out.println("Crapped out, you lose!");
        }
        else if (crapsRoll == 7 || crapsRoll == 11)
        {
            System.out.println("Natural, you win!");
        }
        else
        {
            System.out.println("The sum " + crapsRoll + " is now the point.");

            while (!done) {
                die1 = rnd.nextInt(6) + 1;
                die2 = rnd.nextInt(6) + 1;
                crapsRoll = die1 + die2;

                System.out.println("New value for Dice One: " + die1);
                System.out.println("New value for Dice Two: " + die2);
                System.out.println("The new status of the sum is: " + crapsRoll);

                if (crapsRoll == 7)
                {
                    System.out.println("Got a seven and lost");
                    done = true;
                }
                else if (crapsRoll == point)
                {
                    System.out.println("Made point and won");
                    done = true;
                }
                else
                {
                    System.out.println("Trying for point");
                }
            }
        }
            System.out.println("Do you want to play again? [Y/N]: ");
            repeat = in.nextLine();
    } while(repeat.equalsIgnoreCase("Y"));
}
