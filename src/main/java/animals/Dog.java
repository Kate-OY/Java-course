package animals;

public class Dog extends Animal {

    private String breed;

    public Dog(int age, String name, String breed) {
        super(age, name);
        this.breed = breed;
    }

    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }

    public void fetch(){
        System.out.println(getName() + " fetches a stick");
    }
}
