package org.example; //Пакет классов в папке org.example

public class Employee {
    protected String name; //Объявляем переменные Имя сотрудника
    protected double salary; //Объявляем переменные Зарплата

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    } //Конструктор класса

    public void work() {
        System.out.println("Сотрудник:" + name);
    }
} //Класс который выводит информацию о работе сотрудника


// Внес изменения закоммитил и смерджил
