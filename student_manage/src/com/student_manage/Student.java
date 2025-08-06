package com.student_manage;

public class Student {
    int id;
    private String stName;
    private String stPhone="Didn't Entered";
    private String stCity="Didn't Entered";

    public Student(){
         
    }

    @Override
    public String toString() {
        return
                  "Student Id=" + id +
                "\nStudent Name='" + stName  +
                "\nStudent Phone='" + stPhone  +
                "\nStudent City='" + stCity
                ;
    }

    public Student(int id,String stName, String stPhone, String stCity){
        this.id=id;
        this.stName=stName;
        this.stPhone=stPhone;
        this.stCity=stCity;
    }

    public Student(String stName, String stPhone, String stCity){
         
        this.stName=stName;
        this.stPhone=stPhone;
        this.stCity=stCity;
    }

//Getters ans Setters

    public void setId(int id) {
        this.id = id;
    }

    public void setStName(String stName) {
        this.stName = stName;
    }

    public void setStPhone(String stPhone) {
        this.stPhone = stPhone;
    }

    public void setStCity(String stCity) {
        this.stCity = stCity;
    }

    public String getStCity() {
        return stCity;
    }

    public String getStPhone() {
        return stPhone;
    }

    public String getStName() {
        return stName;
    }

    public int getId() {
        return id;
    }
}
