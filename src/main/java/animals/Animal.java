package animals;

public class Animal {

    private int age;
    private String name;

    public Animal(int age, String name) {
        setAge(age);
        this.name = name;
    }

    public void makeSound() {
        System.out.println("Some sound");
    }

   public void setAge(int age) {
        if(age <= 0){
            this.age = 1;
            return;
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void printInfo() {
        System.out.println("Name: " + getName() + " Age: " + getAge());
    }
}
