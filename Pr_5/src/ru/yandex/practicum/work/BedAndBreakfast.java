package ru.yandex.practicum.work;

public class BedAndBreakfast { // сделайте класс общедоступным

    Integer capacity = 10; // число свободных номеров (10) сохраните в переменную capacity

            Boolean full= false; // сохраните в переменную full значение false - есть номера в наличии

    void book() { // метод для бронирования комнат
        if (full == false) { // если есть свободные номера
            System.out.println("Забронирован ещё один номер!");
            capacity -= 1; // уменьшите количество свободных номеров на один
            printRooms();
            if (capacity == 0) {
                full = true;
            }
        } else {
            System.out.println("Свободных номеров нет!");
        }
    }

    void printRooms() {
        System.out.println("Свободных номеров - " + capacity);
    }

    void free() { // метод для освобождения комнат
        if (capacity < 10) { // если свободных комнат меньше 10
            capacity ++; // увеличиваем количество свободных мест на одно
            System.out.println("Освободился номер!");
            printRooms();
            full = false;
        } else {
            System.out.println("В гостинице только 10 номеров.");
        }
    }

    boolean isFull() {
        return full;
    }
}