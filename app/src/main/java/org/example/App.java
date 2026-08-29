package org.example;

import java.util.Scanner;

public class App {
  public static void main(String[] args) {
      Converter converter = new Converter();
      Scanner scanner = new Scanner(System.in);

      System.out.println("Welcome to the Ounce Conversion Program!");
      System.out.println();
      System.out.print("How many ounces do you have? ");
      int ounces = scanner.nextInt();

      System.out.println("Thank you! Converting ounces to pounds.");
      System.out.println();

      System.out.printf("%d oz is equivalent to %s.%n", ounces, converter.toPoundsAndOunces(ounces));
      System.out.printf("%d oz is equivalent to %s.%n", ounces, converter.toPounds(ounces));
      System.out.println();

      System.out.print("How many pounds do you have? ");
      int pounds = scanner.nextInt();
      System.out.print("How many additional ounces do you have? ");
      int extraOunces = scanner.nextInt();

      System.out.printf("That is %s in total.%n", converter.toOunces(pounds, extraOunces));
      System.out.println();

      System.out.println("Thank you for using the OCP!");
  }
}
