package mainpackage;

import model.Patient;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient[] patients = createPatients();

        // Обробка аргументів командного рядка
        if (args != null && args.length > 0) {
            System.out.println("Аргументи програми: " + Arrays.toString(args));
        }

        // Тестування гетерів та сетерів
        useAllAccessors(patients);

        Scanner sc = new Scanner(System.in);

        // Пошук пацієнтів за діагнозом
        System.out.print("Введіть діагноз для пошуку: ");
        String inputDiagnosis = sc.nextLine().trim();
        System.out.println("\nПацієнти з діагнозом \"" + inputDiagnosis + "\":");
        boolean found = false;
        for (Patient p : patients) {
            if (p.getDiagnosis().equalsIgnoreCase(inputDiagnosis)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println(" (пацієнтів не знайдено)");

        // Пошук пацієнтів за інтервалом номерів медкарт
        System.out.print("\nВведіть початок інтервалу номерів медкарт: ");
        int start = safeReadInt(sc);
        System.out.print("Введіть кінець інтервалу: ");
        int end = safeReadInt(sc);
        System.out.println("\nПацієнти з номером медкарт у інтервалі [" + start + ", " + end + "]:");
        found = false;
        for (Patient p : patients) {
            if (p.getMedicalCardNumber() >= start && p.getMedicalCardNumber() <= end) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) System.out.println(" (пацієнтів не знайдено)");

        // Пошук пацієнтів за префіксом телефону
        System.out.print("\nВведіть цифру або префікс, з якого має починатися номер телефону: ");
        String startDigit = sc.nextLine().trim();
        System.out.println("\nПацієнти, чиї телефони починаються з \"" + startDigit + "\":");
        int count = 0;
        for (Patient p : patients) {
            if (p.getPhone().startsWith(startDigit)) {
                System.out.println(p);
                count++;
            }
        }
        if (count == 0) {
            System.out.println(" (пацієнтів не знайдено)");
        } else {
            System.out.println("Знайдено пацієнтів: " + count);
        }

        sc.close();
    }

    // Створення масиву пацієнтів
    private static Patient[] createPatients() {
        return new Patient[]{
                new Patient(1, "Петренко", "Іван", "Іванович", "Київ", "0931234567", 1001, "Грип"),
                new Patient(2, "Іваненко", "Марія", "Петрівна", "Львів", "0959876543", 1050, "Астма"),
                new Patient(3, "Сидоренко", "Олег", "Олександрович", "Одеса", "0671112233", 1100, "Грип"),
                new Patient(4, "Коваленко", "Наталія", "Ігорівна", "Харків", "0634445566", 1200, "Діабет"),
                new Patient(5, "Шевченко", "Оксана", "Василівна", "Дніпро", "0972223344", 1300, "Астма"),
                new Patient(6, "Бондар", "Андрій", "Володимирович", "Черкаси", "0995556677", 1400, "Гастрит"),
                new Patient(7, "Мельник", "Юлія", "Сергіївна", "Житомир", "0688889999", 1500, "Грип"),
                new Patient(8, "Гнатюк", "Віктор", "Михайлович", "Полтава", "0961112233", 1600, "Алергія"),
                new Patient(9, "Демченко", "Ірина", "Василівна", "Кропивницький", "0943334455", 1700, "Астма"),
                new Patient(10, "Лисенко", "Павло", "Степанович", "Суми", "0925556677", 1800, "Грип")
        };
    }

    // Тестування всіх методів доступу
    private static void useAllAccessors(Patient[] patients) {
        for (Patient p : patients) {
            int id = p.getId();
            String surname = p.getSurname();
            String name = p.getName();
            String patronymic = p.getPatronymic();
            String address = p.getAddress();
            String phone = p.getPhone();
            int card = p.getMedicalCardNumber();
            String diagnosis = p.getDiagnosis();

            p.setId(id);
            p.setSurname(surname);
            p.setName(name);
            p.setPatronymic(patronymic);
            p.setAddress(address);
            p.setPhone(phone);
            p.setMedicalCardNumber(card);
            p.setDiagnosis(diagnosis);

            p.setValue(id, surname, name, patronymic, address, phone, card, diagnosis);
            String patientData = p.getValue();
            System.out.println("Дані пацієнта: " + patientData);
        }
    }

    // Безпечне зчитування цілого числа
    private static int safeReadInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.print("Некоректне число. Спробуйте ще раз: ");
            }
        }
    }
}