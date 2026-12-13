package chapter2Assignment_;
//================================================================================
//********NAME:AHMED.NIDAL.'mohammed abdel azim'.AL.NEDER*********
//********UNIVERSITY NUMBER:1320250014*********
 //================================================================================

import java.util.Objects;

public class Student {
    private String nameStudent;
    private String idStudent;
    private double Grade;

    public Student(String nameStudent, String idStudent, double Grade) {
        this.nameStudent = nameStudent;
        this.idStudent = idStudent;
        this.Grade = Grade;
    }

    public Student(String idStudent) {    //check 
        this.idStudent = idStudent;
    }

    public String getId() {
        return idStudent;
    }

    public String getName() {
        return nameStudent;
    }

    public double getGrade() {
        return Grade;
    }

    @Override
    public String toString() {
        return "ID: " + idStudent + " | Name: " + nameStudent + " | Grade: " + Grade;
    }
 
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Student other = (Student) obj;
        
        
        
        
        return Objects.equals(this.idStudent, other.idStudent);
    }
    
}