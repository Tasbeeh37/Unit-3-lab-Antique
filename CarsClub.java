/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package antiquecarsdriver.java;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ABC
 */
public class CarsClub {// create object related to owner
    private ArrayList<Owner> Owners;

private int ownerID=1000;

    public CarsClub() {
        Owners = new ArrayList<>();
    }

    public ArrayList<Owner> getOwners() {
        return Owners;
    }

    public void setOwners(ArrayList<Owner> Owners) {
        this.Owners = Owners;
    }
    
    public void addOwner(){
        ownerID++;
        Scanner input = new Scanner(System.in);
               
System.out.println("Enrer your name: ");
String name = input.nextLine();

System.out.println("Enrer your phone number:");
int phone = input.nextInt();

Owner owner = new Owner(ownerID, name, phone);

Owners.add(owner);

System.out.println("The owner is added to the list");
    }
    public void addCar(){
        ownerID++;
     Scanner input = new Scanner(System.in);
     
     System.out.println("Enrer your reg: ");
int reg = input.nextInt();

System.out.println("Enrer your phone make:");
String make = input.nextLine();

System.out.println("Enrer your model: ");
String model = input.nextLine();

System.out.println("Enrer your phone mileage:");
int mileage = input.nextInt();

   Car car = new Car( reg, make, model,mileage);
   
   Car.add(owner);
        }
    public void ListOwners(){
                ownerID++;
     Scanner input = new Scanner(System.in);
     
System.out.println("Enter owner ID: ");
    int id = input.nextInt();
    
    Owner foundOwner = null;
    for (Owner o : Owners) {
        if (o.getOwnerID() == id) {
            foundOwner = o;
            break;
        }
    }
    
    if (foundOwner == null) {
        System.out.println("Owner not found.");
        return; 
         }
    
    public void CarsForSale(){
         
     Scanner input = new Scanner(System.in);
     
    // Find the owner
    System.out.println("Enter owner ID: ");
    int ownerIdInput = input.nextInt();
    
    Owner foundOwner = null;
    for (Owner o : Owners) {
        if (o.getOwnerID() == ownerIdInput) {
            foundOwner = o;
            break;
        }
    }
    
    if (foundOwner == null) {
        System.out.println("Owner not found.");
        return;
    }
    
    // Find the car in owner's list
    System.out.println("Enter car registration: ");
    int reg = input.nextInt();
    
    Car foundCar = null;
    for (Car c : foundOwner.getCars()) {
        if (c.getReg() == reg) {
            foundCar = c;
            break;
        }
    }
    
    if (foundCar == null) {
        System.out.println("Car not found.");
        return;
    }
    
    foundOwner.setCarForSale(foundCar); // ✅ aggregation - just storing a reference
    System.out.println("Car set for sale.");
}
public void TestDriverCar(){
         ownerID++;
     Scanner input = new Scanner(System.in);
     
    // Find owner who WANTS to test drive
    System.out.println("Enter ID of owner who wants to test drive: ");
    int driverId = input.nextInt();
    Owner driver = null;
    for (Owner o : Owners) {
        if (o.getOwnerID() == driverId) {
            driver = o;
            break;
        }
    }
    if (driver == null) { System.out.println("Owner not found."); return; }
    
    // Find owner who is SELLING the car
    System.out.println("Enter ID of owner selling the car: ");
    int sellerId = input.nextInt();
    Owner seller = null;
    for (Owner o : Owners) {
        if (o.getOwnerID() == sellerId) {
            seller = o;
            break;
        }
    }
    if (seller == null) { System.out.println("Owner not found."); return; }
    if (seller.getCarForSale() == null) { 
        System.out.println("This owner has no car for sale."); 
        return; 
    }
    
    // Set the test drive car
    driver.setTestDriverCar(seller.getCarForSale()); // ✅ aggregation
    System.out.println("Test drive arranged.");
}
}
