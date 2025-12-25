package com.example.laba4;

public class Student {
    private String name;
    private int misslab;
    private int completedlab;

    public Student(String name, int misslab, int completedlab){
        this.name=name;
        this.misslab=misslab;
        this.completedlab=completedlab;
    }

    public String getName(){
        return name;
    }
    public int getMisslab(){
        return misslab;
    }
    public int getCompletedlab(){
        return completedlab;
    }


}
