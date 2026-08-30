package org.example;

import java.util.Scanner;

public class App {
  public static void main(String[] args) {
      Converter converter = new Converter();
      Scanner scanner = new Scanner(System.in);

      System.out.println("Welcome to the Ounce Conversion Program!");
      System.out.println();
      int ounces = readPositiveNumber(scanner, "How many ounces do you have? ", "number of ounces");


      System.out.println("Thank you! Converting ounces to pounds.");
      System.out.println();

      System.out.printf("%d oz is equivalent to %s.%n", ounces, converter.toPoundsAndOunces(ounces));
      System.out.printf("%d oz is equivalent to %s.%n", ounces, converter.toPounds(ounces));
      System.out.println();

      int pounds = readPositiveNumber(scanner, "How many pounds do you have? ", "number of pounds");
      int extraOunces = readPositiveNumber(scanner, "How many additional ounces do you have? ", "number of additional ounces");

      System.out.printf("That is %s in total.%n", converter.toOunces(pounds, extraOunces));
      System.out.println();

      System.out.println("Thank you for using the OCP!");
  }

  private static int readPositiveNumber(Scanner scanner, String prompt, String inputName) { // prob should be a class
      while (true) {
          System.out.print(prompt);
          String input = scanner.nextLine().trim();

          if (input.isEmpty()) {
              System.out.println("Blank values are not allowed. Please enter the " + inputName + ".");
              continue;
          }

          try {
              int number = Integer.parseInt(input);
              if (number < 0) {
                  System.out.println("Your input should be a positive number. Please enter the " + inputName + ".");
              } else {
                  return number;
              }
          } catch (NumberFormatException e) {
              System.out.println("That is not a number! Please enter the " + inputName + ".");
          }

          System.out.println();

      }
  }
}
