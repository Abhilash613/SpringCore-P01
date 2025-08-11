package org.cfs;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        BeanFactory factory=new ClassPathXmlApplicationContext("Beans.xml");
        ApplicationContext context=new ClassPathXmlApplicationContext("Beans.xml");
        Car car=context.getBean(Car.class);
        car.drive();
    }
}
