package CLI;
import java.util.Random;
import java.util.Scanner;

public class Guessgame{
public static void main(String[]args){

Scanner scanner = new Scanner(System.in);
Random random=new Random();
int right =random.nextInt(100)+1;
int count=0;
int number;
do{
System.out.print("I am thinking of a number between 1 and 100.Take a guess!");
number=scanner.nextInt();
if (number >right){
    System.out.print("Too high ");}
if(number<right){
    System.out.print("Too low");}
count++;
}

while(right!= number);

    System.out.print("You are correct.You took %d guesses"+count);
    scanner.close();
}}
