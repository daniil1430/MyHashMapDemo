package ru.vsu.cs.oop.tolubaev_d_i.demo;

import ru.vsu.cs.oop.tolubaev_d_i.my_hash_map.MyHashMap;
import ru.vsu.cs.oop.tolubaev_d_i.my_hash_map.MyHashMultiMap;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nГЛАВНОЕ МЕНЮ");
            System.out.println("1. MyHashMap");
            System.out.println("2. MyHashMultiMap");
            System.out.println("3. Автотесты");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    runMyHashMapMenu(scanner);
                    break;
                case 2:
                    runMyHashMultiMapMenu(scanner);
                    break;
                case 3:
                    runAutoTests();
                    break;
                case 0:
                    running = false;
                    System.out.println("Выход из программы");
                    break;
                default:
                    System.out.println("Неверный пункт меню");
            }
        }

        scanner.close();
    }

    private static void runMyHashMapMenu(Scanner scanner) {
    }

    private static void runMyHashMultiMapMenu(Scanner scanner) {
    }

    private static void runAutoTests() {
    }
}