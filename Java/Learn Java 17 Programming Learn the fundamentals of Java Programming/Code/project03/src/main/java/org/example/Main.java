package org.example;


public class Main {
    static void main() {

        char x1 = '\u0032';
        System.out.println(x1); //prints: 2

        char x2 = '2';
        System.out.println(x2); //prints: 2

        x2 = 65;
        System.out.println(x2); //prints: A

        char y1 = '\u0041';
        System.out.println(y1); //prints: A

        char y2 = 'A';
        System.out.println(y2); //prints: A

        y2 = 50;
        System.out.println(y2); // prints: 2

        System.out.println(x1 + x2); //prints: 115
        System.out.println(x1 + y1); //prints: 115

    }
}
