package org.example;

import animals.Animal;
import animals.Cat;
import animals.Dog;

public class Main2 {
    public static void main(String[] args) {
        Cat cat1 = new Cat(1,"Marusya", false);
        Cat cat2 = new Cat(7, "Archi", false);
        Dog dog1 = new Dog(2, "Jessica", "Labrador");
        Dog dog2 = new Dog(10, "Sheila", "Aussi");

        cat1.printInfo();
        cat1.makeSound();

        cat2.printInfo();
        cat2.makeSound();

        dog1.printInfo();
        dog1.makeSound();

        dog2.printInfo();
        dog2.makeSound();

        Animal[] animals = {cat1, cat2, dog1, dog2};
        for (Animal animal: animals){
            animal.printInfo();
            animal.makeSound();
        }
    }
}
