import model.Patient;

public class Main {
    static void main(String[] args) {
        // Використання параметра args для усунення попередження
        if (args.length > 0) {
            System.out.println("Аргументи командного рядка: " + String.join(", ", args));
        }

        // Створення масиву об'єктів
        Patient[] patients = createPatients();

        // Використання методів setValue() та getValue() для демонстрації
        System.out.println("Демонстрація методів setValue() ТА getValue() ===");
        Patient demoPatient = patients[0];
        System.out.println("Початкові дані: " + demoPatient.getValue());

        // Використання setValue() для зміни даних
        demoPatient.setValue(1, "Дуб", "Іван", "Іванович", "Київ", "0939999999", 1001, "Грип");
        System.out.println("Оновлені дані: " + demoPatient.getValue());

        // Виведення всього масиву на екран
        System.out.println("\nВесь масив пацієнтів");
        for (Patient patient : patients) {
            System.out.println(patient);
        }

        // Виклик методів для критеріїв пошуку
        System.out.println("\nКритерій А: пацієнтів з вказаним діагнозом ");
        searchByDiagnosis(patients);

        System.out.println("\nКритерій B: список пацієнтів з номером медкарти в інтервалі ");
        searchByMedicalCardInterval(patients);

        System.out.println("\nКритерій C: кількість та список пацієнтів з телефоном, що починається з вказаної цифри ");
        searchByPhonePrefix(patients);
    }

    // Метод A: список пацієнтів з вказаним діагнозом
    private static void searchByDiagnosis(Patient[] patients) {
        String diagnosis = "Грип"; // значення
        System.out.println("Діагноз для пошуку: " + diagnosis);
        boolean found = false;
        for (Patient p : patients) {
            if (p.getDiagnosis().equalsIgnoreCase(diagnosis)) {
                System.out.println(p); // використання toString()
                found = true;
            }
        }
        if (!found) {
            System.out.println("Пацієнтів не знайдено");
        }
    }

    // Метод B: список пацієнтів з номером медкарти в інтервалі
    private static void searchByMedicalCardInterval(Patient[] patients) {
        int start = 1000; // значення
        int end = 1200;   // значення
        System.out.println("Інтервал для пошуку: [" + start + ", " + end + "]");
        boolean found = false;
        for (Patient p : patients) {
            if (p.getMedicalCardNumber() >= start && p.getMedicalCardNumber() <= end) {
                System.out.println(p); // використання toString()
                found = true;
            }
        }
        if (!found) {
            System.out.println("Пацієнтів не знайдено");
        }
    }

    // Метод C: кількість та список пацієнтів з телефоном, що починається з вказаної цифри
    private static void searchByPhonePrefix(Patient[] patients) {
        String prefix = "093"; // значення
        System.out.println("Префікс телефону для пошуку: " + prefix);
        int count = 0;
        for (Patient p : patients) {
            if (p.getPhone().startsWith(prefix)) {
                System.out.println(p); // використання toString()
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Пацієнтів не знайдено");
        } else {
            System.out.println("Знайдено пацієнтів: " + count);
        }
    }

    // Метод для створення масиву об'єктів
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
}