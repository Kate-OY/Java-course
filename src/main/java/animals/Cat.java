package animals;

public class Cat extends Animal {
    private boolean isIndoor;

    public Cat(int age, String name, boolean isIndoor) {
        super(age, name);
        this.isIndoor = isIndoor;
    }

    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }

}
