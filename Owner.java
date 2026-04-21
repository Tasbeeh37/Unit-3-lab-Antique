/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package antiquecarsdriver.java;

import java.util.ArrayList;

/**
 *
 * @author ABC
 */
public class Owner {
private int ownerID;
private String name;
private int phone;
private Car carForSale;// car attribute  first object ,  also this an assoition to ((car class))
private Car carForSaleDrive;// car attribute second object

//An owner can also test drive a car that he/she wishes to buy. cars (name of object), 
private ArrayList<Car> cars;

    public Owner(int ownerID, String name, int phone) {
        this.ownerID = ownerID;
        this.name = name;
        this.phone = phone;
        this.carForSale=null;
        this.carForSaleDrive=null;
        cars=new ArrayList<> ();
    }

    public int getOwnerID() {
        return ownerID;
    }

    public String getName() {
        return name;
    }

    public int getPhone() {
        return phone;
    }

    public Car getCarForSale() {
        return carForSale;
    }

    public Car getCarFoeSaleDrive() {
        return carForSaleDrive;
    }

    
    public ArrayList<Car> getCars() {
        return cars;
    }

    public void setOwnerID(int ownerID) {
        this.ownerID = ownerID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    public void setCarForSale(Car carForSale) {
        this.carForSale = carForSale;
    }

    public void setCarFoeSaleDrive(Car carFoeSaleDrive) {
        this.carForSaleDrive = carFoeSaleDrive;
    }

    public void setCars(ArrayList<Car> cars) {
        this.cars = cars;
    }





}
