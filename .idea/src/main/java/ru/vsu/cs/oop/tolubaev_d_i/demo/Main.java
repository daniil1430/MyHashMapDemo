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
        MyHashMap<String, String> map = new MyHashMap<>();
        boolean running = true;

        while (running) {
            System.out.println("\nMyHashMap - МЕНЮ");
            System.out.println("1. Добавить элемент (put)");
            System.out.println("2. Найти элемент (get)");
            System.out.println("3. Удалить элемент (remove)");
            System.out.println("4. Показать весь MyHashMap (toString)");
            System.out.println("5. Вывод элементов через итератор");
            System.out.println("0. Вернуться в меню");
            System.out.print("Выберите пункт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите строку: ");
                    String key1 = scanner.nextLine();
                    System.out.print("Введите значение: ");
                    String value1 = scanner.nextLine();
                    map.put(key1, value1);
                    System.out.println("Элемент добавлен: " + key1 + " -> " + value1);
                    break;

                case 2:
                    System.out.print("Введите строку для поиска: ");
                    String key2 = scanner.nextLine();
                    String result2 = map.get(key2);
                    if (result2 != null) {
                        System.out.println("Найдено: " + key2 + " -> " + result2);
                    } else {
                        System.out.println("Строка '" + key2 + "' не найдена");
                    }
                    break;

                case 3:
                    System.out.print("Введите строку для удаления: ");
                    String key3 = scanner.nextLine();
                    boolean removed3 = map.remove(key3);
                    if (removed3) {
                        System.out.println("Строка '" + key3 + "' удалена");
                    } else {
                        System.out.println("Строка '" + key3 + "' не найдена");
                    }
                    break;

                case 4:
                    System.out.println("Содержимое MyHashMap:");
                    System.out.println(map);
                    break;

                case 5:
                    System.out.println("Вывод элементов MyHashMap через итератор (for-each):");
                    int count5 = 0;
                    for (String key : map) {
                        System.out.println("  " + key + " -> " + map.get(key));
                        count5++;
                    }
                    if (count5 == 0) {
                        System.out.println("MyHashMap пуст");
                    }
                    System.out.println("Всего элементов: " + count5);
                    break;

                case 0:
                    running = false;
                    System.out.println("Возврат в меню");
                    break;

                default:
                    System.out.println("Неверный пункт меню");
            }
        }
    }

    private static void runMyHashMultiMapMenu(Scanner scanner) {
    }

    private static void runAutoTests() {
    }
}