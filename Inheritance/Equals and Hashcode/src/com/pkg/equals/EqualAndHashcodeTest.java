package com.pkg.equals;

public class EqualAndHashcodeTest {

    static void main(String[] args) {
        Person person1 = new Person("Leon", 30, "abc123");
        Person person2 = new Person("Leon", 30, "abc123");

        System.out.println(person1);
        System.out.println(person2);

        if(person1.equals(person2)){
            System.out.println("Equal");
        }else {
            System.out.println("Not Equal");
        }


    }
}
