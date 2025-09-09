package com.example.streams.streams;

public class Student {
    private Integer id;
    private String name;
    private String lName;

    public Student(Integer id, String name, String lName) {
        this.id = id;
        this.name = name;
        this.lName = lName;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getlName() {
        return lName;
    }

    public void setlName(String lName) {
        this.lName = lName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lName='" + lName + '\'' +
                '}';
    }
}
