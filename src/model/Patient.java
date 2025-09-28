package model;

public class Patient {
    // Приватні поля
    private int id;
    private String surname;
    private String name;
    private String patronymic;
    private String address;
    private String phone;
    private int medicalCardNumber;
    private String diagnosis;

    // Конструктор для створення об'єктів
    public Patient(int id, String surname, String name, String patronymic,
                   String address, String phone, int medicalCardNumber, String diagnosis) {
        this.id = id;
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.address = address;
        this.phone = phone;
        this.medicalCardNumber = medicalCardNumber;
        this.diagnosis = diagnosis;
    }

    // Метод setValue() для доступу до полів
    public void setValue(int id, String surname, String name, String patronymic,
                         String address, String phone, int medicalCardNumber, String diagnosis) {
        this.id = id;
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
        this.address = address;
        this.phone = phone;
        this.medicalCardNumber = medicalCardNumber;
        this.diagnosis = diagnosis;
    }

    // Метод getValue() для доступу до полів
    public String getValue() {
        return toString();
    }

    // Гетери для полів, що використовуються в пошуку
    public String getDiagnosis() {
        return diagnosis;
    }

    public int getMedicalCardNumber() {
        return medicalCardNumber;
    }

    public String getPhone() {
        return phone;
    }

    // Метод toString() для виводу даних
    @Override
    public String toString() {
        return "Пацієнт{" +
                "id=" + id +
                ", Прізвище='" + surname + '\'' +
                ", Ім'я='" + name + '\'' +
                ", По батькові='" + patronymic + '\'' +
                ", Адреса='" + address + '\'' +
                ", Телефон='" + phone + '\'' +
                ", Медична карта=" + medicalCardNumber +
                ", Діагноз='" + diagnosis + '\'' +
                '}';
    }
}