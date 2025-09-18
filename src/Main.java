import java.util.Random;
import java.util.Scanner;

public class Main {
    static Scanner reader = new Scanner(System.in);
    static int number, guess, unitGuess, tensGuess, hundGuess, thousGuess,units, tens, hund, thous;

    public static int isValid(int guess) {
        while (!(guess > 999 && guess < 10000)) {
            System.out.println("you need to guess a 4 digit number");
            System.out.println("enter the next guess");
            guess = reader.nextInt();
        }
        return guess;
    }

    public static void checking(int ogD, int guessD) {
        if (ogD == guessD) {
            System.out.println(guessD+" the digit is in this spot of the number");
        } else if (guessD == units || guessD == tens || guessD == hund || guessD == thous) {
            System.out.println(guessD+" digit is in the number but not in this location");
        } else {
            System.out.println(guessD+" not in the number at all");
        }
    }

    //split the gueesed number into single characters
    public static void split(int guess) {
        unitGuess = guess % 10;
        tensGuess = (guess % 100) / 10;
        hundGuess = (guess / 100) % 10;
        thousGuess = (guess / 100) / 10;
    }

    public static void main(String[] args) {

        Random num = new Random();

        number = num.nextInt(1000, 10000);

        units = number % 10;
        tens = (number % 100) / 10;
        hund = (number / 100) % 10;
        thous = (number / 100) / 10;

        System.out.println("guess a number: ");
        guess = reader.nextInt();
        guess = isValid(guess);

        while (guess != number) {
            System.out.println("your guess was wrong! - let's see if you got something right");
            split(guess);
            checking(units,unitGuess);
            checking(tens,tensGuess);
            checking(hund,hundGuess);
            checking(thous,thousGuess);
            System.out.println("guess a number: ");
            guess = reader.nextInt();
            guess = isValid(guess);
        }
        System.out.println("cg!!! you won!!!");


    }
}