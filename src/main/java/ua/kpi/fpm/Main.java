package ua.kpi.fpm;

import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StoreManager manager = new StoreManager();
        Scanner scanner = new Scanner(System.in);

        manager.addLaptop(new Laptop("Dell", "Latitude 3120", new Processor("Intel Pentium Silver N6000", 1.1), 350.0));
        manager.addLaptop(new Laptop("ASUS", "X415KA", new Processor("Intel Pentium Silver N6000", 1.1), 400.0));
        manager.addLaptop(new Laptop("HP", "Pavilion dv6", new Processor("Intel Core i5", 2.4), 250.0));

        while (true) {
            System.out.println("\n--- Меню Магазину ---");
            System.out.println("1. Показати всі ноутбуки");
            System.out.println("2. Сортувати за ціною (спадання)");
            System.out.println("3. Експортувати в CSV");
            System.out.println("4. Імпортувати з CSV");
            System.out.println("5. Вихід");
            System.out.print("Оберіть опцію: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        manager.getLaptops().forEach(System.out::println);
                        break;
                    case "2":
                        manager.sortLaptopsByPriceDesc();
                        System.out.println("Відсортовано!");
                        break;
                    case "3":
                        try (FileWriter writer = new FileWriter("laptops.csv")) {
                            manager.exportToCsv(writer);
                            System.out.println("Експортовано в laptops.csv");
                        }
                        break;
                    case "4":
                        try (BufferedReader reader = new BufferedReader(new FileReader("laptops.csv"))) {
                            manager.importFromCsv(reader);
                            System.out.println("Імпортовано з laptops.csv");
                        }
                        break;
                    case "5":
                        System.out.println("Вихід...");
                        return;
                    default:
                        System.out.println("Невірний вибір.");
                }
            } catch (Exception e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }
}