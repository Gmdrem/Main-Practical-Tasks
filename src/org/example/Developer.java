package org.example; //Пакет классов в папке org.example

public class Developer extends Employee {
    public Developer(String name, double salary) {
        super(name, salary); //Это конструктор класса Developer
    }

    public void work() {
        System.out.println("Разработчик:" + name);//Класс который выводит информацию о работе сотрудника
    } //Переопределение метода из Employee.
} //Класс Developer, который наследуется от Employee.



// Внес изменения закоммитил и смерджил