package model;

public class Patient {
    private int id;
    private String surname;
    private String name;
    private String patronymic;
    private String address;
    private String phone;
    private int medicalCardNumber;
    private String diagnosis;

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

    // Комплексний сетер для всіх полів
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

    // Комплексний гетер
    public String getValue() {
        return toString();
    }

    // Сетери для окремих полів
    public void setId(int id) { this.id = id; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setName(String name) { this.name = name; }
    public void setPatronymic(String patronymic) { this.patronymic = patronymic; }
    public void setAddress(String address) { this.address = address; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setMedicalCardNumber(int medicalCardNumber) { this.medicalCardNumber = medicalCardNumber; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    // Гетери для окремих полів
    public int getId() { return id; }
    public String getSurname() { return surname; }
    public String getName() { return name; }
    public String getPatronymic() { return patronymic; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public int getMedicalCardNumber() { return medicalCardNumber; }
    public String getDiagnosis() { return diagnosis; }

    @Override
    public String toString() {
        return "Пацієнт{" +
                "id" + id +
                ", Прізвище'" + surname + '\'' +
                ", Ім'я'" + name + '\'' +
                ", По батькові'" + patronymic + '\'' +
                ", Адреса'" + address + '\'' +
                ", Телефон'" + phone + '\'' +
                ", Медична карта" + medicalCardNumber +
                ", Діагноз'" + diagnosis + '\'' +
                '}';
    }
}