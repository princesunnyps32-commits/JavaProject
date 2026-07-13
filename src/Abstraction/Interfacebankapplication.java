package Abstraction;

import java.util.Scanner;

interface Bank
{
 void accountdetails();
 void Balance();
 void Withdraw();
 void Deposit();
}


class SBI implements Bank
{
 Scanner sc = new Scanner(System.in);

 String name;
 int accNo;
 String bankName = "SBI";

 double balance;
 double minBalance = 1000;


 public void accountdetails()
 {
     System.out.print("Enter Account Holder Name: ");
     name = sc.nextLine();

     System.out.print("Enter Account Number: ");
     int accNo = sc.nextInt();

     System.out.println("Account Details");
     System.out.println("Name       : " + name);
     System.out.println("Account No : " + accNo);
     System.out.println("Bank Name  : " + bankName);
 }


 public void Balance()
 {
     System.out.println("Current Balance: ₹" + balance);
 }


 public void Withdraw()
 {
     System.out.print("Enter amount to withdraw: ");
     double amount = sc.nextDouble();

     balance = balance - amount;
     System.out.println("Updated balance is " + balance);
 }


 public void Deposit()
 {
     System.out.print("Enter amount to deposit: ");
     double amount = sc.nextDouble();

     balance = balance + amount;

     System.out.println("Deposit Successful!");
     System.out.println("Updated Balance: ₹" + balance);
 }



public class Interfacebankapplication
{
 public static void main(String[] args)
 {
     SBI obj = new SBI();

     obj.accountdetails();
     obj.Balance();
     obj.Deposit();
     obj.Withdraw();
     obj.Balance();
 }
}

}