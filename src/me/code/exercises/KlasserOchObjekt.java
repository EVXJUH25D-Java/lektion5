package me.code.exercises;

public class KlasserOchObjekt {

    /*
    I huvudklassen, skapa ett nytt Person-objekt och lägg in två valfria värden på name och age
    Skriv ut informationen om personen (objektet) med hjälp av System.out.println
    Skapa en klass som kan representera maträtter
    Skapa tre objekt utifrån klassen från förra övningen (välj exempelvis dina tre favoriträtter)
    Du vill kunna representera filmer, hur gör du?
    Skapa tre objekt av dina favoritfilmer
    Du vill kunna representera bilar, hur gör du?
    Skapa tre objekt av dina favorit(bil)modeller
     */

    public static void run() {
        // 4. I huvudklassen, skapa ett nytt Person-objekt och lägg in två valfria värden på name och age
        Person ironman = new Person();
        ironman.name = "Ironman";
        ironman.age = 45;

        // 5. Skriv ut informationen om personen (objektet) med hjälp av System.out.println
        System.out.println("Name: " + ironman.name + ", Age: " + ironman.age);
        // 5. Alternativ lösning, den anropar automatiskt .toString() på objektet (på grund av System.out.println)
        System.out.println(ironman);

        // 7. Skapa tre objekt utifrån klassen från förra övningen (välj exempelvis dina tre favoriträtter)
        // Detta är ett alternativ till en lång constructor (kallas Builder pattern)
        Dish tacos = new Dish("Tacos")
                .withCategory("Food")
                .withCookingTime(20 * 60 * 1000)
                .withProtein(20)
                .withCalories(500)
                .withIngredients(new String[]{"Köttfärs", "Gurka", "Tomat"})
                .withWeight(250.0);

        // 9. Skapa tre objekt av dina favoritfilmer
        Movie lordOfTheRings = new Movie(
                "Lord of the Rings",
                "A movie about a dangerous ring.",
                new String[]{},
                "fantasy",
                5000,
                10.0
        );

        // 11. Skapa tre objekt av dina favorit(bil)modeller
        Car audi = new Car("Audi", "A7", "Black", "AAA111");
    }

    // 1. Skapa en ny klass med namnet Person
    // Klasser innanför andra klasser måste ha "static" också
    public static class Person {

        // 2. Lägg in ett fält i Person som heter name med datatypen String
        public String name;

        // 3. Lägg in ett nytt fält i Person som heter age med datatypen int
        public int age;

        // 5. Alternativ lösning för att visa hur toString fungerar
        @Override
        public String toString() {
            return "Person{" + "name='" + name + '\'' + ", age=" + age + '}';
        }
    }

    // 6. Skapa en klass som kan representera maträtter
    public static class Dish {

        public String name;
        public String category;
        public long cookingTimeMS;
        public String[] ingredients;

        public double weight;
        public int protein;
        public int calories;

        public Dish(String name) {
            this.name = name;
        }

        public Dish withCategory(String category) {
            this.category = category;
            return this;
        }

        public Dish withCookingTime(long cookingTimeMS) {
            this.cookingTimeMS = cookingTimeMS;
            return this;
        }

        public Dish withIngredients(String[] ingredients) {
            this.ingredients = ingredients;
            return this;
        }

        public Dish withWeight(double weight) {
            this.weight = weight;
            return this;
        }

        public Dish withCalories(int calories) {
            this.calories = calories;
            return this;
        }

        public Dish withProtein(int protein) {
            this.protein = protein;
            return this;
        }
    }

    // 8. Du vill kunna representera filmer, hur gör du?
    public static class Movie {

        public String title;
        public String description;
        public String[] actors;
        public String genre;
        public long lengthMS;
        public double rating;

        public Movie(String title, String description, String[] actors, String genre, long lengthMS, double rating) {
            this.title = title;
            this.description = description;
            this.actors = actors;
            this.genre = genre;
            this.lengthMS = lengthMS;
            this.rating = rating;
        }

        public void addRating() {
            this.rating += 1.0;
        }
    }

    // 10. Du vill kunna representera bilar, hur gör du?
    public static class Car {

        public String color;
        public String model;
        public String brand;
        public int mileage;
        public int gas;
        public String registrationNumber;

        public Car(String brand, String model, String color, String registrationNumber) {
            this.model = model;
            this.brand = brand;
            this.color = color;
            this.registrationNumber = registrationNumber;
            this.mileage = 0;
            this.gas = 0;
        }

        public void drive() {
            this.mileage += 10;
            this.gas -= 10;
        }

        public void brake() {
            this.mileage += 2;
            this.gas -= 2;
        }

        public void honk() {
            System.out.println("Tut tut!");
        }

        public void signal() {
            System.out.println("Jag ska svänga!");
        }

        public void refuel(int additionalGas) {
            this.gas += additionalGas;
        }
    }
}
