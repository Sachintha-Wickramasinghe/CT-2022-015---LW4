package Q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
//        Dog dog=new Dog();
//        dog.setName("Tommy");
//
//        Cat cat = new Cat();
//        cat.setName("Kitty");
//        Pet pet = new Pet();
//
//
//        System.out.println(dog.getName() + ": " + dog.speak());
//        System.out.println(cat.getName() + ": " + cat.speak());
//        System.out.println(pet.speak());

        Scanner scanner = new Scanner(System.in);

        Pet[] pets = new Pet[100];
        int count = 0;

        while (true){
            System.out.print("Enter pet name (STOP to end):");
            String name = scanner.nextLine();

            if(name.equalsIgnoreCase("Stop")){
                break;
            }

            System.out.print("Enter pet type (c for cat,d for dog)");
            char type = scanner.nextLine().charAt(0);

            if (type =='c'){
                Cat cat = new Cat();
                cat.setName(name);

                System.out.print("Enter coat color");
                cat.setCoatColor(scanner.nextLine());

                pets[count]=cat;

            } else if (type =='d') {
                Dog dog = new Dog();
                dog.setName(name);

                System.out.print("Enter weight: ");
                dog.setWeight(scanner.nextDouble());
                scanner.nextLine();

                pets[count] = dog;
            }else {
                System.out.println("Invalid type");
                continue;
            }
            count++;
        }
        System.out.println("\nCats:");
        for(int i=0; i<count;i++){
            if (pets[i] instanceof Cat){
                Cat cat=(Cat) pets[i];

                System.out.println(
                        "Name: "+ cat.getName()+", Type: Cat"+", Coat Color: "+cat.getCoatColor()
                );
            }
        }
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
        scanner.close();
    }
}
