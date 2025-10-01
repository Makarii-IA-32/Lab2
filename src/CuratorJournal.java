import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Address {
    private String street;
    private int house;
    private int apartment;

    public Address(String street, int house, int apartment) {
        this.street = street;
        this.house = house;
        this.apartment = apartment;
    }

    public String getStreet() { return street; }
    public int getHouse() { return house; }
    public int getApartment() { return apartment; }

    @Override
    public String toString() {
        return street + ", буд. " + house + ", кв. " + apartment;
    }
}

class StudentRecord {
    private String lastName;
    private String firstName;
    private LocalDate birthDate;
    private String phone;
    private Address address;

    public StudentRecord(String lastName, String firstName, LocalDate birthDate, String phone, Address address) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.address = address;
    }

    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public LocalDate getBirthDate() { return birthDate; }
    public String getPhone() { return phone; }
    public Address getAddress() { return address; }

    @Override
    public String toString() {
        return "Прізвище: " + lastName + "\n" +
                "Ім'я: " + firstName + "\n" +
                "Дата народження: " + birthDate.format(DateTimeFormatter.ofPattern("dd.MM.yyyy")) + "\n" +
                "Телефон: " + phone + "\n" +
                "Адреса: " + address + "\n";
    }
}

public class CuratorJournal {
    private static final List<StudentRecord> journal = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Журнал куратора ===");
            System.out.println("1. Додати запис");
            System.out.println("2. Показати всі записи");
            System.out.println("0. Вихід");
            System.out.print("Виберіть опцію: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                addRecord();
            } else if (choice.equals("2")) {
                displayAllRecords();
            } else if (choice.equals("0")) {
                System.out.println("До побачення!");
                scanner.close();
                return;
            } else {
                System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }

    private static void addRecord() {
        System.out.println("\n--- Додавання нового запису ---");

        String lastName = getValidName("Введіть прізвище студента: ");
        String firstName = getValidName("Введіть ім'я студента: ");
        LocalDate birthDate = getValidDate("Введіть дату народження (dd.MM.yyyy): ");
        String phone = getValidPhone("Введіть телефон студента (+380 XX XXX XX XX): ");
        Address address = getAddress();

        StudentRecord record = new StudentRecord(lastName, firstName, birthDate, phone, address);
        journal.add(record);
        System.out.println("\nЗапис успішно додано!");
    }

    private static String getValidName(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty() && Character.isUpperCase(input.charAt(0)) && input.matches("[а-яА-Яєїіґ][а-яєїіґ\\s]*")) {
                return input;
            }
            System.out.println("Невірний формат. Ім'я має починатися з великої літери і містити лише кирилицю. Спробуйте ще раз.");
        } while (true);
    }

    private static LocalDate getValidDate(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input, DATE_FORMATTER);
            } catch (Exception e) {
                System.out.println("Невірний формат дати. Використовуйте dd.MM.yyyy. Спробуйте ще раз.");
            }
        } while (true);
    }

    private static String getValidPhone(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (input.matches("\\+380\\s?\\d{2}\\s?\\d{3}\\s?\\d{2}\\s?\\d{2}")) {
                return input;
            }
            System.out.println("Невірний формат телефону. Використовуйте +380 XX XXX XX XX. Спробуйте ще раз.");
        } while (true);
    }

    private static Address getAddress() {
        String street = getValidStreet("Введіть вулицю: ");
        int house = getValidNumber("Введіть номер будинку: ");
        int apartment = getValidNumber("Введіть номер квартири: ");
        return new Address(street, house, apartment);
    }

    private static String getValidStreet(String prompt) {
        String input;
        do {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Вулиця не може бути порожньою. Спробуйте ще раз.");
        } while (true);
    }

    private static int getValidNumber(String prompt) {
        int number;
        do {
            System.out.print(prompt);
            try {
                number = Integer.parseInt(scanner.nextLine().trim());
                if (number > 0) {
                    return number;
                }
                System.out.println("Номер має бути більше 0. Спробуйте ще раз.");
            } catch (Exception e) {
                System.out.println("Невірний формат числа. Спробуйте ще раз.");
            }
        } while (true);
    }

    private static void displayAllRecords() {
        if (journal.isEmpty()) {
            System.out.println("\nЖурнал порожній.");
            return;
        }
        System.out.println("\n--- Всі записи в журналі ---");
        for (int i = 0; i < journal.size(); i++) {
            System.out.println((i + 1) + ". " + journal.get(i));
            System.out.println("---");
        }
    }
}