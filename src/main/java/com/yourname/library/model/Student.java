package com.yourname.library.model;

public class Student extends AbstractUser {
    //Öğrenci sınıfımız bu soyut sınıftan türetildiği için (extends), ortak özellikleri
    //tekrar yazmamıza gerek kalmadı. Sadece öğrenciye özgü metotları buraya ekledik.

    public Student(int id, String firstName, String lastName, String tcNo, String email, String password, String studentNumber, String phone) {
        super(id, firstName, lastName, tcNo, email, password, studentNumber, phone);
    }

    @Override
    public String getUserType() {
        return "Student";
    }
}