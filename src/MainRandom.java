import java.util.Random; //Подключение класса Random из стандартной библиотеки Java.

public class MainRandom {
    private static final String[] messages = {
            "Привет, Иван", "Задача успешно выполнена", "У меня дефект"
    }; //Объявление массива из трёх строк
    private static int getRandomIndex() {
        Random random = new Random();
        return random.nextInt(3); // 0, 1 или 2
    } // Метод, который генерирует случайное числа от 0 до 2
    public static void printRandomMessage() {
        int index = getRandomIndex();
        System.out.println(messages[index]);
    } // Метод, который выводит случайную строку из трех, в соответствии со случайно сгенерированным индексом
    public static void main(String[] args) {
        printRandomMessage();
    } //Вызываем метод printRandomMessage(), который берёт случайный индекс и печатает строку.
}
