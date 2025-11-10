package org.example; //Пакет классов в папке org.example

public class Manager extends Employee {
    public Manager(String name, double salary) {
        super(name, salary);//Это конструктор класса Manager
    }

    public void work() {
        System.out.println("Руководитель:" + name ); //Класс который выводит информацию о работе сотрудника
    } //Переопределение метода из Employee.
} //Класс Manager, который наследуется от Employee



// Внес изменения закоммитил и смерджил