package Q6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Pet[] pets = new Pet[100];
        Cat[] cats = new Cat[100];
        Dog[] dogs = new Dog[100];

        int petCount = 0;
        int catCount = 0;
        int dogCount = 0;

        int choice;

        do {
            System.out.println("\n1. Add Cat");
            System.out.println("2. Add Dog");
            System.out.println("3. Remove Cat");
            System.out.println("4. Remove Dog");
            System.out.println("0. Quit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    Cat cat = new Cat();

                    System.out.print("Enter cat name: ");
                    cat.setName(sc.nextLine());

                    System.out.print("Enter coat color: ");
                    cat.setCoatColor(sc.nextLine());

                    cats[catCount++] = cat;
                    pets[petCount++] = cat;

                    System.out.println("Cat added.");
                    break;

                case 2:
                    Dog dog = new Dog();

                    System.out.print("Enter dog name: ");
                    dog.setName(sc.nextLine());

                    System.out.print("Enter weight: ");
                    dog.setWeight(sc.nextDouble());
                    sc.nextLine();

                    dogs[dogCount++] = dog;
                    pets[petCount++] = dog;

                    System.out.println("Dog added.");
                    break;

                case 3:
                    System.out.print("Enter cat name to remove: ");
                    String catName = sc.nextLine();

                    // Remove from cat array
                    for (int i = 0; i < catCount; i++) {
                        if (cats[i].getName().equalsIgnoreCase(catName)) {

                            for (int j = i; j < catCount - 1; j++) {
                                cats[j] = cats[j + 1];
                            }

                            catCount--;
                            break;
                        }
                    }

                    // Remove from pet array
                    for (int i = 0; i < petCount; i++) {
                        if (pets[i].getName().equalsIgnoreCase(catName)) {

                            for (int j = i; j < petCount - 1; j++) {
                                pets[j] = pets[j + 1];
                            }

                            petCount--;
                            break;
                        }
                    }

                    System.out.println("Cat removed.");
                    break;

                case 4:
                    System.out.print("Enter dog name to remove: ");
                    String dogName = sc.nextLine();

                    // Remove from dog array
                    for (int i = 0; i < dogCount; i++) {
                        if (dogs[i].getName().equalsIgnoreCase(dogName)) {

                            for (int j = i; j < dogCount - 1; j++) {
                                dogs[j] = dogs[j + 1];
                            }

                            dogCount--;
                            break;
                        }
                    }

                    // Remove from pet array
                    for (int i = 0; i < petCount; i++) {
                        if (pets[i].getName().equalsIgnoreCase(dogName)) {

                            for (int j = i; j < petCount - 1; j++) {
                                pets[j] = pets[j + 1];
                            }

                            petCount--;
                            break;
                        }
                    }

                    System.out.println("Dog removed.");
                    break;

                case 0:
                    System.out.println("Program terminated.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

            // Display current lists
            System.out.println("\nCats:");
            for (int i = 0; i < catCount; i++) {
                System.out.println(
                        cats[i].getName() + " - " +
                                cats[i].getCoatColor());
            }

            System.out.println("\nDogs:");
            for (int i = 0; i < dogCount; i++) {
                System.out.println(
                        dogs[i].getName() + " - " +
                                dogs[i].getWeight() + "kg");
            }

        } while (choice != 0);

        sc.close();
    }
}