package com.example.student;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAnnotation {
    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(StudentConfig.class);

        Student s = context.getBean(Student.class);
        s.display();
    }
}