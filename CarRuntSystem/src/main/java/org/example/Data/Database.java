package org.example.Data;

import java.util.ArrayList;
import java.util.List;

public class Database {
    private List<Car> cars;
    private List<Customer> customers;
    private List<employe> employe;

    public Database() {



        this.cars = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.employe = new ArrayList<>();

        // Initialize with your data
        seedDatabase();
    }

    private void seedDatabase() {
        // Adding the cars from your list
        cars.add(new Car(101, "Toyota Camry", 50.99));
        cars.add(new Car(102, "Honda Accord", 60.98));
        cars.add(new Car(103, "Ford Mustang", 120.98));
        cars.add(new Car(104, "BMW X5", 200.50));
        cars.add(new Car(105, "Mercedes C200", 180.50));
        cars.add(new Car(106, "Kia Optima", 45.90));
        cars.add(new Car(107, "Nissan Sunny", 35.99));
        //Customers
        customers.add(new Customer("Mohammed", "568669771","Mo11223344"));
        customers.add(new Customer("Ahmed", "21535181","imgegnrgk"));
        customers.add(new Customer("Osama", "12483198","Osama-11"));
        customers.add(new Customer("Hassan", "5456213", "kfenrfjeng"));
        customers.add(new Customer("hamed", "21486435","jknfvndfvndfi"));
        //employed
        employe.add(new employe(102, 28, 3500, "Osama", "456 Oak Ave", "sarah@company.com", "555-0102","Osama-11"));
        employe.add(new employe(103, 35, 5000, "John", "789 Pine Rd", "john.d@company.com", "555-0103","Mo112233"));
        employe.add(new employe(104, 24, 2800, "Layla", "321 Maple St", "layla@company.com", "555-0104","Mo112233"));
        employe.add(new employe(105, 42, 6500, "Mohammed", "654 Birch Ln", "khalid@company.com", "555-0105","Mo112233"));

    }

    // Getters to access the data
    public List<Car> getAllCars() {
        return cars;
    }
    public  List<Customer> getAllCustomers() {return customers;}
    public void  addCar(int id,String name ,double price){
        cars.add(new Car(id , name , price));
    }

    public void addCustomer(String name,String phone,String password) {
        customers.add(new Customer(name, phone,password));

    }


    public List<employe> getallemploye() {
        return employe;
    }
    public void addEmploye(employe employe){
        this.employe.add(employe);
    }
    private List<String[]> paymentHistory = new ArrayList<>(); // Stores [CustomerName, CarModel, Total]

    public void addPaymentRecord(String customer, String car, String total) {
        paymentHistory.add(new String[]{customer, car, total});
    }

    public List<String[]> getPaymentHistory() {
        return paymentHistory;
    }
}