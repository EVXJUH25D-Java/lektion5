package me.code;

import me.code.exercises.Arrayer;
import me.code.exercises.KlasserOchObjekt;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        if (true) {
            GuessNumber.run();
            return;
        }
        // Arrayer.run();

        // ArrayList
        ArrayList<String> languages = new ArrayList<>();
        languages.add("Java");
        languages.add("C#");
        languages.add("HTML");
        languages.add("CSS");

        languages.remove("HTML");
        languages.remove(0);

        for (int i = 0; i < languages.size(); i++) {
            String language = languages.get(i);

            System.out.println("- " + language);
        }

        // HashMap
        HashMap<String, String> phoneNumbers = new HashMap<>();
        phoneNumbers.put("Ironman", "543795843");
        phoneNumbers.put("Superman", "20938502");
        phoneNumbers.put("Superman", "00938502");

        // Key - Value pair

        String phoneNumber = phoneNumbers.get("Ironman");

        HashMap<String, Person> studentGrades;

        HashMap<String, Integer> playerPoints = new HashMap<>();
        playerPoints.put("Ironman", 5);
        playerPoints.put("Superman", 1);
        playerPoints.put("Hulk", 9);

        // int points = playerPoints.get("Hulk");
        System.out.println(playerPoints.get("Hulk"));

        playerPoints.remove("Superman");

        for (Map.Entry<String, Integer> entry : playerPoints.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        // Måndag, Tisdag, Onsdag, Torsdag, Fredag, Lördag, Söndag
        Day day = Day.MONDAY;
    }
}
