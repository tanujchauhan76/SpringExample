package car.example.constructor.injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationConstructorInjection.xml");
        // Retrieve the Car bean from the Spring context

        Car myCar = (Car) context.getBean("myCar");
        myCar.displayDetails();

    }
}
