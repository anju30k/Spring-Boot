package com.example.demo;

import org.springframework.core.io.ClassPathResource;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.Resource;

@SuppressWarnings("deprecation")
public class Test {
    public static void main(String[] args) {
        // Load Spring.xml from classpath
        Resource res = new ClassPathResource("Spring.xml");

        // Create BeanFactory
        BeanFactory bf = new XmlBeanFactory(res);

        // Get bean
        Student student = (Student) bf.getBean("s");
        System.out.println("Student" + student);
        System.out.println(student);
    }
}
