package com.googl.MavenBasicProject;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class App {
    public static void main(String[] args) {
       ApplicationContext context = new ClassPathXmlApplicationContext("in/sp/resources/applicationContext.xml");
       Student student = (Student) context.getBean("student");
       student.displayInfo();
    }
}
