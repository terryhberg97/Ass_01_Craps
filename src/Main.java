//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.Random;
void main() {
    Scanner in = new Scanner(System.in);
    Random rnd = new Random();
    int rndCrapsGameOff = rnd.nextInt(13);
    int rndCrapsGame = rnd.nextInt(12) + 2;
    int dieOff = rnd.nextInt(6);
    int die = rnd.nextInt(6) + 1;
    int die1 = rnd.nextInt(6) + 1;
    int die2 = rnd.nextInt(6) + 1;
    int crapsRoll = die1 + die2;
    int crapsRollSum;
    int crapsRoll2;
    String repeat = "";

    do {
        
        System.out.println("The sum of the dice rolled is: " + crapsRoll);
        if (crapsRoll == 2) {
            System.out.println("Crapped out, you lose!");
        } else if (crapsRoll == 3) {
            System.out.println("Crapped out, you lose!");
        } else if (crapsRoll == 12) {
            System.out.println("Crapped out, you lose!");
        } else if (crapsRoll == 7) {
            System.out.println("Natural, you win!");
        } else if (crapsRoll == 11) {
            System.out.println("Natural, you win!");
        } else {
            System.out.println("The sum " + crapsRoll + " is now the point.");
            crapsRoll = die1 + die2;
            crapsRollSum = crapsRoll;
            crapsRoll2 = crapsRoll + crapsRollSum;
            System.out.println("New status of roll: " + crapsRoll2);
        }
            System.out.println("Do you want to play again? [Y/N]: ");
            repeat = in.next();
    } while(repeat.equalsIgnoreCase("Y"));
}
