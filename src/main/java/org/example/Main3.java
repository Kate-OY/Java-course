package org.example;

import java.util.*;

public class Main3 {
    public static void main(String[] args) {
        List<String> students = new ArrayList<>();
        students.add("Harry");
        students.add("Sheldon");
        students.add("Penny");
        students.add("Monika");
        students.add("Rachel");

        for(String student: students){
            System.out.println(student);
        }

        students.remove(1);
        System.out.println("Size of students: " + students.size());

        students.contains("Monika");
        System.out.println(students.contains("Monika"));

        Map<String, Integer> grades = new HashMap<>();
        grades.put("Harry", 10);
        grades.put("Sheldon", 8);
        grades.put("Penny", 9);
        grades.put("Monika", 11);
        grades.put("Rachel", 10);

        for (Map.Entry grade : grades.entrySet()){
            System.out.println(grade.getKey() + " : " + grade.getValue());
        }

        System.out.println("Updated grades: ");
        grades.put("Harry", 9);
        for (Map.Entry grade : grades.entrySet()){
            System.out.println(grade.getKey() + " : " + grade.getValue());
        }

        double sum = 0;
        for (int grade : grades.values()) {
            sum += grade;
        }

        double average = sum / grades.size();
        System.out.println("Average grade: " + average);

       int maxGrade = Collections.max(grades.values());
       grades.entrySet()
                .stream()
                .filter(student -> student.getValue() == maxGrade)
                .forEach(student -> System.out.println("Best student: " + student.getKey()
                        + ", grade: " + student.getValue()));
    }
}