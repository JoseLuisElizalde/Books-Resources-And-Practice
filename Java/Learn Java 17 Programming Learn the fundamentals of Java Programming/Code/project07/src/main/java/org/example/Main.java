package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {


        int i = 42;
        System.out.println("Base Binaria");
        System.out.println("------------------------------------\n");
        System.out.println(Integer.toString(i, 2)); // 101010
        System.out.println(Integer.toBinaryString(i)); // 101010
        System.out.println(0b101010); // 42

        System.out.println("\nBase Octal");
        System.out.println("------------------------------------\n");
        System.out.println(Integer.toString(i, 8)); // 52
        System.out.println(Integer.toOctalString(i)); // 52
        System.out.println(052); //42

        System.out.println("\nBase Decimal");
        System.out.println("------------------------------------");
        System.out.println(Integer.toString(i, 10)); //42
        System.out.println(Integer.toString(i)); // 42
        System.out.println(42); //42

        System.out.println("\nBase Hexadecimal");
        System.out.println("------------------------------------");
        System.out.println(Integer.toString(i, 16)); // 2a
        System.out.println(Integer.toHexString(i)); // 2a
        System.out.println(0x2a); // 42

    }
}
