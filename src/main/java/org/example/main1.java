package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class main1 {
    public static void main(String[] args){
        System.out.println("hello Raj");
        ApplicationContext context=new ClassPathXmlApplicationContext("config.xml");

        Main student1=(Main) context.getBean("student1");
        System.out.println(student1);
    }
}
