package com.example.autowire.constructor;

public class Car {
    private Specification specification;

    public Car(Specification specification) {
        this.specification = specification;
    }

    public void setSpecification(Specification specification) {
        this.specification = specification;
    }

    public void displayDetails() {
        System.out.println("Car Details: " + specification.toString());
    }


    /*
     * ==================================================
     * SPRING INTERVIEW NOTES: AUTOWIRE BY NAME AND TYPE
     * ==================================================
     *
     * Q1. What is the difference between autowire byName and byType?
     * A1. byName matches a property name to a bean name.
     *     byType matches a property type to a bean type.
     *     byName is exact-name based; byType is exact-type based.
     *     byType can fail with multiple matching beans unless a primary
     *     bean or qualifier resolves the ambiguity.
     *
     * Q2. How does Spring resolve dependencies using autowire byName?
     * A2. Spring looks for a bean whose name matches the property name.
     *     If a matching bean exists, Spring injects it.
     *     If no matching bean exists, the dependency cannot be resolved.
     *
     * Q3. What happens when multiple beans of the same type exist
     *     when using autowire byName?
     * A3. byName uses the property name, not the bean type, so multiple
     *     beans of the same type do not create an ambiguity if exactly one
     *     bean has the required name. If no matching bean name exists,
     *     the dependency is not resolved.
     */

}
