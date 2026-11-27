public class BloxburgGame {
public static void main(String[] args) {
Business idiot = new Business("BloxBurger", "BloxBuilder", 5000.0);
idiot.hireEmployee("Jane Doe", "Cashier", 500.0);
System.out.println("Welcome to the Bloxburg Business Simulator!");
int total = Business.getTotalBusinesses(); System.out.println("Total businesses created: " + total);
String n = idiot.getName(); System.out.println("Business: " + n);
String o = idiot.getOwner(); System.out.println("Owner: " + o);
double f1 = idiot.getFunds(); System.out.println("Funds before taxes: " + f1);
idiot.payTaxes(); double f2 = idiot.getFunds(); 
System.out.println("Funds after taxes: " + f2);
idiot.displayStatus();
}
}