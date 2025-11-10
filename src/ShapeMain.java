import org.shapes.Circle; //Импортируют класс Circle из пакета org.shapes.
import org.shapes.Rectangle; //Импортируют класс Rectangle из пакета org.shapes.
import org.shapes.Shape; //Импортируют класс Shape из пакета org.shapes.

public class ShapeMain {
    public static void main(String[] args) {
        Shape circle = new Circle(); //Создаём объект круг
        Shape rectangle = new Rectangle(); //Создаём объект прямоугольник

        circle.draw(); //Объект класса, будет выполнен метод draw() из Circle:
        rectangle.draw(); //Объект класса, будет выполнен метод draw() из Rectangle:
    }
}
