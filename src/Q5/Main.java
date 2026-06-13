package Q5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Pet[] pets = new Pet[100];
        int count = 0;

        while (true) {

            System.out.print("Enter pet name (STOP to end): ");
            String name = sc.nextLine();

            if (name.equalsIgnoreCase("STOP")) {
                break;
            }

            System.out.print("Enter pet type (c for cat, d for dog): ");
            char type = sc.nextLine().charAt(0);

            if (type == 'c') {

                Cat cat = new Cat();
                cat.setName(name);

                System.out.print("Enter coat color: ");
                cat.setCoatColor(sc.nextLine());

                pets[count] = cat;
            }
            else if (type == 'd') {

                Dog dog = new Dog();
                dog.setName(name);

                System.out.print("Enter weight: ");
                dog.setWeight(sc.nextDouble());
                sc.nextLine(); // clear buffer

                pets[count] = dog;
            }
            else {
                System.out.println("Invalid type!");
                continue;
            }

            count++;
        }

        // Display Cats
        System.out.println("\nCats:");
        for (int i = 0; i < count; i++) {
            if (pets[i] instanceof Cat) {
                Cat cat = (Cat) pets[i];

                System.out.println(
                        "Name: " + cat.getName() +
                                ", Type: Cat" +
                                ", Coat Color: " + cat.getCoatColor()
                );
            }
        }

        // Display Dogs
        System.out.println("\nDogs:");
        for (int i = 0; i < count; i++) {
            if (pets[i] instanceof Dog) {
                Dog dog = (Dog) pets[i];

                System.out.println(
                        "Name: " + dog.getName() +
                                ", Type: Dog" +
                                ", Weight: " + dog.getWeight()
                );
            }
        }

        sc.close();
    }
}