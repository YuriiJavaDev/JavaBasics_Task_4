package com.yurii.pavlenko;

/**
 * Task 4: Identifying and explaining compilation errors.
 */

public class Task_4_App {
    public static void main(String[] args) {

        int number = 10;

        // int number = 20;
        // Error: Variable redeclaration. In Java, you cannot declare two variables with the same name in the same scope.

        // int uninitialized;
        // Optimization: Unused variable. While the declaration itself is technically valid,
        // using it without initialization causes a compilation error (Variable might not have been initialized).
        // It is removed to comply with Clean Code principles as it serves no purpose.

        // System.out.println(uninitialized);
        // Error: Local variable not initialized. Local variables must be assigned a value before they can be read.

        // String text = 123;
        // Error: Type mismatch. Java is a strongly typed language; an 'int' cannot be directly assigned to a 'String' variable.

        // System.out.println(undeclaredVariable);
        // Error: Cannot resolve symbol. You cannot use a variable that has not been declared.

        System.out.println(number);
    }
}