// // Abstract class declaration
abstract class Animal {
    // Abstract method (no body)
    public abstract void makeSound();
    
    // Concrete method (with body)
    public void sleep() {
        System.out.println("Animal is sleeping.");
    }
}

// Subclass (concrete class)
class Dog extends Animal {
    // Providing implementation for the abstract method
    @Override
    public void makeSound() {
        System.out.println("Woof! Woof!");
    }
}

// Main class to demonstrate usage
public class Prep {
    public static void main(String[] args) {
        Animal myDog = new Dog(); // Object of subclass referenced by abstract class type
        myDog.makeSound(); // Output: Woof! Woof!
        myDog.sleep();     // Output: Animal is sleeping.
    }
}
