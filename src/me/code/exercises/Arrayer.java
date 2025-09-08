package me.code.exercises;

import static me.code.exercises.KlasserOchObjekt.Person;

public class Arrayer {

    public static void run() {
        // 1. Skapa en array av int med storlek tre och lägg in tre valfria tal
        {
            int[] numbers1 = new int[3];
            numbers1[0] = 1;
            numbers1[1] = 3;
            numbers1[2] = 10;

            int[] numbers2 = new int[]{1, 3, 10};
        }

        // 2. Skriv ut alla värden i arrayen från förra övningen med System.out.println
        {
            int[] numbers = new int[]{1, 3, 10};
            for (int i = 0; i < numbers.length; i++) {
                System.out.println("- " + numbers[i]);
            }
        }

        // 3. Skapa en array med två valfria namn
        {
            String[] names = new String[]{
                    "Ironman",
                    "Superman"
            };
        }

        // 4. Skapa en array med dina favoriträtter (använd klassen från Klasser & objekt övning 6)
        {
            KlasserOchObjekt.Dish[] dishes = {
                    new KlasserOchObjekt.Dish("Tacos")
                            .withCategory("Food")
                            .withCookingTime(20 * 60 * 1000)
                            .withProtein(20)
                            .withCalories(500)
                            .withIngredients(new String[]{"Köttfärs", "Gurka", "Tomat"})
                            .withWeight(250.0),

                    new KlasserOchObjekt.Dish("Spaghetti Carbonara")
                            .withCategory("Food")
                            .withCookingTime(25 * 60 * 1000)
                            .withProtein(18)
                            .withCalories(650)
                            .withIngredients(new String[]{"Spaghetti", "Bacon", "Ägg", "Parmesan"})
                            .withWeight(300.0),

                    new KlasserOchObjekt.Dish("Caesar Salad")
                            .withCategory("Food")
                            .withCookingTime(15 * 60 * 1000)
                            .withProtein(12)
                            .withCalories(350)
                            .withIngredients(new String[]{"Isbergssallad", "Krutonger", "Parmesan", "Caesardressing"})
                            .withWeight(200.0),

                    new KlasserOchObjekt.Dish("Grilled Salmon")
                            .withCategory("Food")
                            .withCookingTime(18 * 60 * 1000)
                            .withProtein(35)
                            .withCalories(400)
                            .withIngredients(new String[]{"Lax", "Citron", "Dill", "Olivolja"})
                            .withWeight(220.0),

                    new KlasserOchObjekt.Dish("Chicken Curry")
                            .withCategory("Food")
                            .withCookingTime(45 * 60 * 1000)
                            .withProtein(28)
                            .withCalories(550)
                            .withIngredients(new String[]{"Kyckling", "Kokosmjölk", "Curry", "Ris"})
                            .withWeight(350.0),

                    new KlasserOchObjekt.Dish("Vegetable Stir Fry")
                            .withCategory("Food")
                            .withCookingTime(12 * 60 * 1000)
                            .withProtein(8)
                            .withCalories(280)
                            .withIngredients(new String[]{"Broccoli", "Paprika", "Morötter", "Sojasås"})
                            .withWeight(200.0),

                    new KlasserOchObjekt.Dish("Beef Steak")
                            .withCategory("Food")
                            .withCookingTime(15 * 60 * 1000)
                            .withProtein(42)
                            .withCalories(600)
                            .withIngredients(new String[]{"Nötkött", "Salt", "Peppar", "Rosmarin"})
                            .withWeight(280.0),

                    new KlasserOchObjekt.Dish("Mushroom Risotto")
                            .withCategory("Food")
                            .withCookingTime(35 * 60 * 1000)
                            .withProtein(10)
                            .withCalories(480)
                            .withIngredients(new String[]{"Risris", "Svamp", "Parmesan", "Vitlök"})
                            .withWeight(320.0),

                    new KlasserOchObjekt.Dish("Fish and Chips")
                            .withCategory("Food")
                            .withCookingTime(30 * 60 * 1000)
                            .withProtein(25)
                            .withCalories(750)
                            .withIngredients(new String[]{"Torsk", "Potatis", "Mjöl", "Ärt"})
                            .withWeight(400.0),

                    new KlasserOchObjekt.Dish("Greek Moussaka")
                            .withCategory("Food")
                            .withCookingTime(90 * 60 * 1000)
                            .withProtein(22)
                            .withCalories(520)
                            .withIngredients(new String[]{"Aubergine", "Lammkött", "Bechamelsås", "Tomat"})
                            .withWeight(380.0)
            };
        }


        {
            // 5. Ta in fem tal med Scanner och lägg in dem i en array (du kan även slumpa fram dessa fem tal om du vill)
            double[] randomNumbers = new double[5];

            for (int i = 0; i < randomNumbers.length; i++) {
                double random = Math.random();
                randomNumbers[i] = random;

                System.out.println("- " + random);
            }

            // 6. Skriv ut det största talet
            double largest = 0.0;
            for (int i = 0; i < randomNumbers.length; i++) {
                double number = randomNumbers[i];

                if (number > largest) {
                    largest = number;
                }
            }

            System.out.println("Largest: " + largest);

            // 7. Skriv ut det minsta talet
            double smallest = 1.0;
            for (int i = 0; i < randomNumbers.length; i++) {
                double number = randomNumbers[i];

                if (number < smallest) {
                    smallest = number;
                }
            }

            System.out.println("Smallest: " + smallest);

            // 8. Skriv ut medelvärdet
            double sum = 0.0;
            for (int i = 0; i < randomNumbers.length; i++) {
                sum += randomNumbers[i];
            }

            System.out.println("Average: " + (sum / (double) randomNumbers.length));

            // 9. Skriv ut summan av alla tal
            sum = 0.0;
            for (int i = 0; i < randomNumbers.length; i++) {
                sum += randomNumbers[i];
            }

            System.out.println("Sum: " + sum);
        }

        // 10. Skapa en array med fyra personer (använd existerande klass eller skapa en ny Person klass med namn och ålder). Räkna ut summan av alla åldrar
        {
            // Array of 10 different people
            Person[] people = new Person[10];

            people[0] = new Person();
            people[0].name = "Anna";
            people[0].age = 25;

            people[1] = new Person();
            people[1].name = "Erik";

            people[1].age = 34;
            people[2] = new Person();
            people[2].name = "Sofia";
            people[2].age = 19;

            people[3] = new Person();
            people[3].name = "Magnus";
            people[3].age = 42;

            people[4] = new Person();
            people[4].name = "Emma";
            people[4].age = 28;

            people[5] = new Person();
            people[5].name = "Johan";
            people[5].age = 31;

            people[6] = new Person();
            people[6].name = "Astrid";
            people[6].age = 67;

            people[7] = new Person();
            people[7].name = "Lars";
            people[7].age = 15;

            people[8] = new Person();
            people[8].name = "Ingrid";
            people[8].age = 53;

            people[9] = new Person();
            people[9].name = "Oscar";
            people[9].age = 22;

            int sum = 0;
            for (int i = 0; i < people.length; i++) {
                sum += people[i].age;
            }

            System.out.println("Sum of ages: " + sum);
        }
    }
}
