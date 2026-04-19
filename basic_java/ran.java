import java.util.Random;

public class ran {
    public static void main(String[] args) {
        Random rand = new Random();
        int randomNumber = rand.nextInt(1, 10);
        System.out.println("Random number between 1 and 10: " + randomNumber);
    }
}