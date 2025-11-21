package StudentManagementSystem;

import java.sql.Date;

public class Student {
    private int id;
    private String name;
    private String rollNo;
    private String fatherName;
    private String gender;
    private String city;
    private Date dob;

    // Constructor for creating new student (without ID, as it's auto-generated)
    public Student(String name, String rollNo, String fatherName, String gender, String city, Date dob) {
        this.name = name;
        this.rollNo = rollNo;
        this.fatherName = fatherName;
        this.gender = gender;
        this.city = city;
        this.dob = dob;
    }

    // Constructor for retrieving from DB (with ID)
    public Student(int id, String name, String rollNo, String fatherName, String gender, String city, Date dob) {
        this.id = id;
        this.name = name;
        this.rollNo = rollNo;
        this.fatherName = fatherName;
        this.gender = gender;
        this.city = city;
        this.dob = dob;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getFatherName() { return fatherName; }
    public void setFatherName(String fatherName) { this.fatherName = fatherName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Date getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Roll No: %s | Father: %s | Gender: %s | City: %s | DOB: %s",
                id, name, rollNo, fatherName, gender, city, dob);
    }
}