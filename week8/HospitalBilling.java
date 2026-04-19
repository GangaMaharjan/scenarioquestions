class Patient {
String name;
int age;
int noofdays;
double charge;
Patient(String name, int age, int noofdays, double charge) {
this.name = name;
this.age = age;
this.noofdays = noofdays;
this.charge = charge;
}
double getBill() {
double total = noofdays * charge;
if (noofdays > 5) {
total = total - (total * 0.10);
}
return total;
}
}
public class HospitalBilling {
public static void main(String[] args) {
Patient p1 = new Patient("Mr.Dangol", 30, 3, 30000);
Patient p2 = new Patient("Miss.Maharjan", 15, 2, 1000);
System.out.println("Patient: " + p1.name + ", Bill: Rs." + p1.getBill());
System.out.println("Patient: " + p2.name + ", Bill: Rs." + p2.getBill());
}
}