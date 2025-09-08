package me.code;

import java.util.ArrayList;
import java.util.Scanner;

public class Recipe {

    String name;
    ArrayList<String> ingredients;
    ArrayList<String> instructions;
    double rating;

    public Recipe(String name, double rating) {
        this.name = name;
        this.rating = rating;
        this.ingredients = new ArrayList<>();
        this.instructions = new ArrayList<>();
    }

    public void printRecipe() {
        System.out.println("\n# " + this.name);

        System.out.println("  Ingredienser:");
        for (int i = 0; i < this.ingredients.size(); i++) {
            String ingredient = this.ingredients.get(i);
            System.out.println("\t" + (i + 1) + ". " + ingredient);
        }

        System.out.println("\n  Instruktioner:");
        for (int i = 0; i < this.instructions.size(); i++) {
            String instruction = this.instructions.get(i);
            System.out.println("\t" + (i + 1) + ". " + instruction);
        }
    }

    public void makeRecipe() {
        if (!this.checkIfUserHasAllIngredients()) {
            return;
        }

        for (int i = 0; i < this.instructions.size(); i++) {
            String instruction = this.instructions.get(i);

            // Kul effekt för att vänta 3 sekunder mellan varje steg
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ignore) {
            }

            System.out.println("Steg " + (i + 1) + ": " + instruction);
        }

        System.out.println("Du har lagat: " + this.name);
    }

    private boolean checkIfUserHasAllIngredients() {
        Scanner scanner = new Scanner(System.in);
        int userIngredientCount = 0;

        for (int i = 0; i < this.ingredients.size(); i++) {
            String ingredient = this.ingredients.get(i);

            System.out.println("Har du: " + ingredient + "?");
            String answer = scanner.nextLine();

            if (answer.equalsIgnoreCase("Ja")) {
                userIngredientCount++;
            }
        }

        if (userIngredientCount < this.ingredients.size()) {
            System.out.println("Du har tyvärr inte tillräckligt med ingredienser för att laga " + this.name);
            return false;
        } else {
            System.out.println("Låt oss börja laga " + this.name);
            return true;
        }
    }

    public void addIngredient(String ingredient) {
        this.ingredients.add(ingredient);
    }

    public void addInstruction(String instruction) {
        this.instructions.add(instruction);
    }
}
