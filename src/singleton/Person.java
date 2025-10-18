package singleton;

import java.util.Random;

public class Person {

    String name;
    Aadhar aadhar;

    Person(String name)
    {
        this.name = name;
        Random random = new Random();
        this.aadhar = Aadhar.getInstance(random.nextLong(100000000000L,999999999999L));
    }

    public void displayPersonDetails()
    {
        System.out.println("Person name   : "+this.name);
        System.out.println("Aadhar number : "+aadhar.getAadharNumber());
    }
}
