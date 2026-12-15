package car.example.bean;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        //ApplicationContext is the central interface to provide configuration for an application.
        // It is used to load bean definitions, wire beans together, and manage their lifecycle.
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationBeanContext.xml");

        //ClassPathXmlApplicationContext is a concrete implementation of ApplicationContext that loads context
        // definitions from an XML file located in the classpath.
        //ClassPathXmlApplicationContext is responsible for loading the Spring application context from the specified
        // XML configuration file. It reads the bean definitions and initializes the beans accordingly.
        //Interview Question: What is the difference between ApplicationContext and ClassPathXmlApplicationContext in Spring?
        // Answer: ApplicationContext is an interface that provides the central configuration for a Spring application,
        // while ClassPathXmlApplicationContext is a concrete implementation of ApplicationContext that loads context
        // definitions from an XML file located in the classpath.

        //yahan humne getBean method ka use karke MyBean class ka object create kiya hai. getBean method bean id ke
        // through bean ko retrieve karta hai.

        MyBean myBean = (MyBean) context.getBean("myBean");
        System.out.println(myBean);
    }
}
