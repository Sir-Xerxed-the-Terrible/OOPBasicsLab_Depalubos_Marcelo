/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trial;

/**
 *
 * @author Student
 */
public class Trial {

    void displayInfo() {
        System.out.println();
    }

    public static void main(String[] args) {
        {
            Student Marcelo = new Student();
            Marcelo.setName("Marcelo");
            System.out.println("Enter Student Name: " + Marcelo.getName());
            System.out.println("Enter Student Age: " + Marcelo.setAge());
            System.out.println("Enter Student grade: " + Marcelo.setGrade());
        }
        {
            Student Marcelo = new Student();
            Marcelo.setName("Marcelo");
            System.out.println("\nStudent Information: ");
            System.out.println("Enter Student Name: " + Marcelo.getName());
            System.out.println("Enter Student Age: " + Marcelo.setAge());
            System.out.println("Enter Student grade: " + Marcelo.setGrade());

        }
        {
        Vehicle ToyotaAE86 = new Vehicle();
        ToyotaAE86.setbrand("ToyotaAE86");
        ToyotaAE86.setmodel("AE86");
        System.out.println("\nVehicle Status: ");
        System.out.println("Brand: " + ToyotaAE86.setbrand());
        System.out.println("Model: " + ToyotaAE86.setmodel());
        System.out.println("Speed: " + ToyotaAE86.setspeed() + "km/h");
        System.out.println("After accelerating by 16.3  km/h: " + ToyotaAE86.addspeed() + "km/h");
        
        }
        {
            
        }

    }
}
