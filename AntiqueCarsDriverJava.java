/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package antiquecarsdriver.java;

import java.util.Scanner;

/**
 *
 * @author ABC
 */
public class AntiqueCarsDriverJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        // To read the object must use scanner
        Scanner input = new Scanner(System.in);
        
        CarsClub carsClub = new CarsClub();
        boolean finish=false;
        do{System.out.println("Please choose an option from the following menu:\n" +
"1.Add Owner to the system\n" +
"2.Add car to Owners list of cars\n" +
"3.List an owners cars\n" +
"4.Set car for sale\n" +
"5.Organize a test drive of a car\n" +
"6.Exit \n");
        
     int menuChoise = input.nextInt();
     
     if (menuChoise == 1){
         carsClub.addOwner();
     } else if (menuChoise== 2){
         carsClub.addCar();
     }else if (menuChoise == 3){
         carsClub.ListOwners();
     }else if (menuChoise == 4){
         carsClub.CarsForSale();
     }else if (menuChoise == 5){
         carsClub.CarsForSale();
     }else{
         finish=true;
     }
        }while(finish=false);
        
    }  
    
}
