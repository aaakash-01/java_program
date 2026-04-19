package java_new_feature;


//Game should have the following methods:
//Constructor to generate the random number
//takeUserInput() to take a user input of number
//isCorrectNumber() to detect whether the number entered by the user is true
//Use properties such as noOfGuesses(int), etc to get this task done!
import java.util.Random;
import java.util.Scanner;
class Game {
    public int randomNumber;
    public int inputNumber;
    public int noOfGuesses = 0;

       Game() {
        Random random = new Random();
        this.randomNumber = random.nextInt(1, 100);
        }

    void TakeUserInput() {
        System.out.println("Guess the number.");
        Scanner sc = new Scanner(System.in);
        inputNumber = sc.nextInt();
    }

    boolean isCorrectNumber() {
        noOfGuesses++;
        if (inputNumber == randomNumber) {
            System.out.format("Yes you guessed it right, it was %d\nYou guessed it in %d attempts", randomNumber, noOfGuesses);
            return true;
        } else if (inputNumber < randomNumber) {
            System.out.println("too Low.....");
        } else {
            System.out.println("too high....." );
        }
        return false;
    }
}
public class lets_play_to_java_code {
    public static void main(String[] args) {
Game g =new Game();
boolean b= false;
while (!b){
    g.TakeUserInput();

    b= g.isCorrectNumber();
}

    }
}
