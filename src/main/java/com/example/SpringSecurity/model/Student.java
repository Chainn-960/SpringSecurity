package com.example.SpringSecurity.model;

public class Student {

    private int id;
    private String name;
    private int marks;



     public Student(int id, String name, int marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
     }

    /**
     * @retint return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return String return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return int return the marks
     */
    public int getMarks() {
        return marks;
    }

    /**
     * @param marks the marks to set
     */
    public void setMarks(int marks) {
        this.marks = marks;
    }
    
       
}