package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        System.out.println(Byte.MIN_VALUE); //prints: -128
        System.out.println(Byte.MAX_VALUE); //prints: 127

        System.out.println(Short.MIN_VALUE); //prints: -32768
        System.out.println(Short.MAX_VALUE); //prints: 32767

        System.out.println(Integer.MIN_VALUE); //prints: 2,147,483,648
        System.out.println(Integer.MAX_VALUE); //prints: 2,147,483,647

        System.out.println(Long.MIN_VALUE); //prints: -9223372036854775808
        System.out.println(Long.MAX_VALUE); //prints: 9223372036854775807

        System.out.println((int) Character.MIN_VALUE); //prints: 0
        System.out.println((int) Character.MAX_VALUE); //prints: 65,535
    }
}
