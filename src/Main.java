package org.example; //Пакет классов в папке org.example

public class Main {
    public static void main(String[] args) {
        Employee m = new Manager("Иван", 250000); //Объект менеджер
        Employee d = new Developer("Петр", 20000); //Объект Разработчик
        Employee e = new Employee("Борис", 100000); //Объект сотрудник

        m.work(); // Вызовется work() из класса Manager
        d.work(); // Вызовется work() из класса Developer
        e.work(); // Вызовется work() из класса Employee
    }
}



// Внес изменения закоммитил и смерджил