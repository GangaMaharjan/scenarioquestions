import java.util.Scanner;
class BankAccount {
int accNo;
String name;
double balance;
BankAccount(int accNo, String name, double balance) {
this.accNo = accNo;
this.name = name;
this.balance = balance;
}
void deposit(double amt) {
balance = balance + amt;
}
boolean withdraw(double amt) {
if (amt <= balance) {
balance = balance - amt;
return true;
}
return false;
}
double getBalance() {
return balance;
}
}
public class BankSystem {
public static void main(String[] args) {
BankAccount a1 = new BankAccount(1, "shyam", 15000);
BankAccount a2 = new BankAccount(2, "Ram", 9000);
a1.deposit(30000);
a2.withdraw(40000);
System.out.println("Account 1 balance: " + a1.getBalance());
System.out.println("Account 2 balance: " + a2.getBalance());
}
}