/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package antiquecarsdriver.java;

/**
 *
 * @author ABC
 */
public class Car {
    private int reg;
    private String make;
    private String model;
    private int mileage;

    public Car(int reg, String make, String model, int mileage) {
        this.reg = reg;
        this.make = make;
        this.model = model;
        this.mileage = mileage;
    }

    public int getReg() {
        return reg;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getMileage() {
        return mileage;
    }

    public void setReg(int reg) {
        this.reg = reg;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

 
}
