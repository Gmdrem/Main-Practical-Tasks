package instruments;

public interface Playable {
    void play(int stringsCount);
} //Метод принимает параметр — количество струн, позволяет разным инструментам играть с разным числом струн.
//Интерфейс Playable