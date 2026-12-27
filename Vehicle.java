import java.util.Scanner;
abstract class Vehicle{
    protected  String vehicleNumber;
    protected  String vehicleName;
    protected  double rentalPrice;
    Vehicle(String number, String name, double price){
        vehicleNumber=number;
        vehicleName=name;
        rentalPrice=price;
    }
    abstract double calculateRent(int days);
}
class Car extends Vehicle{
    Car(String number,String name,double price){
        super(number,name,price);
    }
    @Override
    double calculateRent(int days){
        double rent=rentalPrice*days;
        return rent +(rent*10/100);
    }
}
class Bike extends Vehicle {
    Bike(String number,String name,double price){
        super(number,name,price);
    }
    @Override
    double calculateRent(int days){
        double rent=rentalPrice*days;
        return rent+(rent*5/100);
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String type=sc.next();
        String number=sc.next();
        String name=sc.next();
        double price=sc.nextDouble();
        int days=sc.nextInt();
        Vehicle v;
        if(type.equalsIgnoreCase("Car")){
            v=new Car(number,name,price);
        } 
        else{
            v=new Bike(number,name,price);
        }
        System.out.println("Vehicle Type: " + type);
        System.out.println("Vehicle Name: " + name);
        System.out.println("Total Rent: " + v.calculateRent(days));
    }
}