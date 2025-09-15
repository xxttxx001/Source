import shape.Circle;
import shape.Rectangle;
import shape.Shape;
import shape.Square;
import animal.Cat;
import animal.Dog;
import animal.Cow;
import animal.Animal;

public class Main {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal cat = new Cat();
        Animal cow = new Cow();

        System.out.println(dog.makeSound());
        System.out.println(cat.makeSound());
        System.out.println(cow.makeSound());

        Shape circle = new Circle(4);
        Shape rectangle = new Rectangle(7, 10);
        Shape square = new Square(3);

        System.out.println("Circle area: " + circle.area());
        System.out.println("Rectangle area: " + rectangle.area());
        System.out.println("Square area: " + square.area());
    }
}
