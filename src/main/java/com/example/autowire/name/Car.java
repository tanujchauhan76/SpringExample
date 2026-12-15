package com.example.autowire.name;

public class Car {
    private Specification specification;

 /*   public void setSpecification(Specification specification) {
        this.specification = specification;
    }*/

    public void displayDetails() {
        System.out.println("Car Details: " + specification.toString());
    }
    //Yahan 2-3 Interview Questions bhi aa sakte hai like: 1. What is the difference between autowire byName and byType in Spring? 2. Can you explain how Spring resolves dependencies when using autowire byName? 3. What happens if there are multiple beans of the same type when using autowire byName?
    //Inke answer niche diye gaye hai:
    //1. The difference between autowire byName and byType in Spring is that byName matches the property name with the bean name, while byType matches the property type with the bean type. In byName, the property name must match the bean name exactly, while in byType, the property type must match the bean type exactly. If there are multiple beans of the same type, byType will throw an exception, while byName will not.
    //2. When using autowire byName, Spring resolves dependencies by looking for a bean with the same name as the
    // property name. If a matching bean is found, it is injected into the property. If no matching bean is found,
    // Spring will throw an exception. If there are multiple beans of the same type, Spring will throw an exception
    // as well. 3. THird question ka answer niche hai answer is: If there are multiple beans of the same type when using autowire byName, Spring will throw an exception indicating that it cannot resolve the dependency. This is because autowire byName relies on matching the property name with the bean name, and if there are multiple beans of the same type, Spring cannot determine which one to inject. To resolve this, you can either use a different autowiring strategy (like byType or constructor injection) or specify a unique bean name for each bean of the same type.
}
