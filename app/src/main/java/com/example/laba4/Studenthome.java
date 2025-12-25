package com.example.laba4;

import java.util.Arrays;
import java.util.List;

public class Studenthome {
    public static final List<Student> students = Arrays.asList(
            new Student("Михайлов Л.С.",5,1),
            new Student("Калашников Д.Н.",3,1),
            new Student("Иванов И.И.",4,0),
            new Student("Гаджиев Г.М.",6,1));

    public static List<Student> getStudents(){
        return students;
    }
    public static Student getStudentBypos(int position) {
        if (position >= 0 && position < students.size()) {
            return students.get(position);
        }
        return null;
    }
}

