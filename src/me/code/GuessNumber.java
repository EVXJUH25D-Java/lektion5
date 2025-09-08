package me.code;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class GuessNumber {

    public static final int MAX_GUESSES = 1000;

    public static void run() {
        Random random = new Random();
        int randomNumber = random.nextInt(10 - 1 + 1) + 1;

        ArrayList<Integer> guesses = new ArrayList<>();

        for (int i = 0; i < MAX_GUESSES; i++) {
            System.out.println("Gör en gissning: ");
            Scanner scanner = new Scanner(System.in);
            int guess = scanner.nextInt();

            if (guesses.contains(guess)) {
                System.out.println("Du har redan gissat på det numret!");
                i--;
                continue;
            }

            guesses.add(guess);

            if (guess == randomNumber) {
                System.out.println("Grattis! Du vann. Numret var " + randomNumber);
                return;
            } else {
                System.out.println("Fel gissning, försök igen. Du har " + (MAX_GUESSES - i - 1) + " gissningar kvar");
            }
        }

        System.out.println("Tyvärr gissade du fel alla gånger. Numret var " + randomNumber);
    }
}
