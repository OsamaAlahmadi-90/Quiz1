import java.util.Arrays;
import java.util.Scanner;

public class Exam {
   public static void main(String[] args){
       Scanner input = new Scanner(System.in);

       /* 1 Write a Java program that accept three numbers from the user and print the largest number .*/
       System.out.print("Enter first Number: ");
       double num1 = input.nextDouble();
       System.out.print("Enter second Number: ");
       double num2 = input.nextDouble();
       System.out.print("Enter third Number: ");
       double num3 = input.nextDouble();

       if(num1 >= num2 && num1>=num3){
           System.out.println("Largerst number is: "+num1);
       }else if(num2 >= num1 && num2>=num3){
           System.out.println("Largerst number is: "+num2);
       }else {
           System.out.println("Largerst number is: "+num3);
       }

       input.nextLine();
       /* 2 Write a Java program that accept a String and a number from the user,
       then print the character in the given index */

       System.out.print("Enter a String: ");
       String word = input.nextLine();
       System.out.println("Enter an index to print the String's character");
       int ind = input.nextInt();

       if(ind >= word.length()){
           System.out.println("You have entered an out of bound index");
       }else {
           System.out.println("The character is: "+word.charAt(ind));
       }

       /* 3 Write a program to enter the numbers till the user wants
       and at the end it should display the sum entered .*/

       System.out.println("\nHow many numbers do you want to sum? ");
       int num4 = input.nextInt();
       double sum = 0;
       for (int i=0; i<num4; i++){
           System.out.println("Enter Number: ");
           double number = input.nextDouble();
           sum += number;
       }

       System.out.println("The total sum of the numbers is: "+sum +"\n");


       /* 4 Write a Java program to find positive and negative numbers of a given array: */

       int[] array1 = {10, -21 , 30, 31, -25,};
       for (int i=0; i<array1.length;i++){
           if (array1[i] >0){
               System.out.println(array1[i] + " is a Positive number");
           } else if(array1[i] < 0){
               System.out.println(array1[i] + " is a Negative number");
           } else {
               System.out.println(array1[i]+ " The number is a Zero ");
           }
       }

       /*5 Write a Java program to find a shortest word of a given array: */
       String[] array2 = {"Tuwaiq","Bootcamp","Student","Java"};

       String shortestWord = array2[0];

       for (int i=1; i<array2.length; i++){
           if (array2[i].length() < shortestWord.length()){
               shortestWord = array2[i];
           }
       }

       System.out.print("\nThe array is: ");
       for (String w: array2){System.out.print(w +" ");}
       System.out.println("\nShortest word in the array is: "+shortestWord);

   }
}