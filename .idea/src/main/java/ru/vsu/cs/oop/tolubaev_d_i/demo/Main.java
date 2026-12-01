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
        MyHashMultiMap<String, String> multiMap = new MyHashMultiMap<>();
        boolean running = true;

        while (running) {
            System.out.println("\nMyHashMultiMap - МЕНЮ");
            System.out.println("1. Добавить элемент (put)");
            System.out.println("2. Найти элементы по строке (get)");
            System.out.println("3. Удалить строку (removeKey)");
            System.out.println("4. Удалить значение (removeValue)");
            System.out.println("5. Показать весь MyHashMultiMap (toString)");
            System.out.println("6. Вывод элементов через итератор");
            System.out.println("0. Вернуться в меню");
            System.out.print("Выберите пункт: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите строку: ");
                    String key6 = scanner.nextLine();
                    System.out.print("Введите значение: ");
                    String value6 = scanner.nextLine();
                    multiMap.put(key6, value6);
                    System.out.println("Элемент добавлен: " + key6 + " -> " + value6);
                    break;

                case 2:
                    System.out.print("Введите строку для поиска: ");
                    String key7 = scanner.nextLine();
                    List<String> result7 = multiMap.get(key7);
                    if (result7 != null) {
                        System.out.println("Найдены значения для '" + key7 + "': " + result7);
                    } else {
                        System.out.println("Строка '" + key7 + "' не найдена");
                    }
                    break;

                case 3:
                    System.out.print("Введите строку для удаления: ");
                    String key8 = scanner.nextLine();
                    boolean removed8 = multiMap.removeKey(key8);
                    if (removed8) {
                        System.out.println("Строка '" + key8 + "' и все её значения удалены");
                    } else {
                        System.out.println("Строка '" + key8 + "' не найдена");
                    }
                    break;

                case 4:
                    System.out.print("Введите строку (ключ): ");
                    String keyRem = scanner.nextLine();
                    System.out.print("Введите значение для удаления: ");
                    String valRem = scanner.nextLine();
                    boolean removedVal = multiMap.removeValue(keyRem, valRem);
                    if (removedVal) {
                        System.out.println("Значение '" + valRem + "' удалено у строки '" + keyRem + "'");
                    } else {
                        System.out.println("Не удалось удалить. Проверьте строку и значение.");
                    }
                    break;

                case 5:
                    System.out.println("Содержимое MyHashMultiMap:");
                    System.out.println(multiMap);
                    break;

                case 6:
                    System.out.println("Вывод элементов MyHashMultiMap через итератор (for-each):");
                    int count10 = 0;
                    for (String key : multiMap) {
                        System.out.println("  " + key + " -> " + multiMap.get(key));
                        count10++;
                    }
                    if (count10 == 0) {
                        System.out.println("MyHashMultiMap пуст");
                    }
                    System.out.println("Всего элементов: " + count10);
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

    private static void runAutoTests() {
        System.out.println("\nАВТОТЕСТЫ");

        int passed = 0;
        int failed = 0;

        System.out.println("\nТест1: MyHashMap - put и get");
        MyHashMap<String, String> map1 = new MyHashMap<>();
        map1.put("Вторник", "поесть");
        map1.put("Среда", "учиться");
        if ("поесть".equals(map1.get("Вторник")) && "учиться".equals(map1.get("Среда"))) {
            System.out.println("Пройден");
            passed++;
        } else {
            System.out.println("Провален");
            failed++;
        }

        System.out.println("Тест2: MyHashMap - перезапись значения");
        map1.put("Вторник", "убрать постель");
        if ("убрать постель".equals(map1.get("Вторник"))) {
            System.out.println("Пройден");
            passed++;
        } else {
            System.out.println("Провален");
            failed++;
        }

        System.out.println("Тест3: MyHashMap - remove");
        boolean removed = map1.remove("Среда");
        if (removed && map1.get("Среда") == null) {
            System.out.println("Пройден");
            passed++;
        } else {
            System.out.println("Провален");
            failed++;
        }

        System.out.println("Тест4: MyHashMap - remove несуществующей строки");
        boolean removed2 = map1.remove("Пятница");
        if (!removed2) {
            System.out.println("Пройден");
            passed++;
        } else {
            System.out.println("Провален");
            failed++;
        }

        System.out.println("Тест5: MyHashMap - итератор (for-each)");
        MyHashMap<String, String> map2 = new MyHashMap<>();
        map2.put("A", "1");
        map2.put("B", "2");
        map2.put("C", "3");
        int count = 0;
        for (String key : map2) {
            count++;
        }
        if (count == 3) {
            System.out.println("Пройден");
            passed++;
        } else {
            System.out.println("Провален");
            failed++;
        }

        System.out.println("Тест6: MyHashMultiMap - put и get");
        MyHashMultiMap<String, String> multiMap1 = new MyHashMultiMap<>();
        multiMap1.put("Вторник", "поесть");
        multiMap1.put("Вторник", "убрать постель");
        multiMap1.put("Вторник", "поспать");
        List<String> values1 = multiMap1.get("Вторник");
        if (values1 != null && values1.size() == 3) {
            System.out.println("Пройден");
            passed++;
        } else {
            System.out.println("Провален");
            failed++;
        }

        System.out.println("Тест7: MyHashMultiMap - removeKey");
        boolean removed3 = multiMap1.removeKey("Вторник");
        if (removed3 && multiMap1.get("Вторник") == null) {
            System.out.println("Пройден");
            passed++;
        } else {
            System.out.println("Провален");
            failed++;
        }

        System.out.println("Тест8: MyHashMultiMap - итератор (for-each)");
        MyHashMultiMap<String, String> multiMap2 = new MyHashMultiMap<>();
        multiMap2.put("A", "1");
        multiMap2.put("B", "2");
        multiMap2.put("C", "3");
        int count2 = 0;
        for (String key : multiMap2) {
            count2++;
        }
        if (count2 == 3) {
            System.out.println("Пройден");
            passed++;
        } else {
            System.out.println("Провален");
            failed++;
        }

        System.out.println("\nРЕЗУЛЬТАТЫ: " + passed + " пройдено, " + failed + " провалено");
    }
}