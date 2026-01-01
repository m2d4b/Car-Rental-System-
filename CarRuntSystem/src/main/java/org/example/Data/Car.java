package org.example.Data;

public class Car
{
    private int id;
    private String model;
    private double price;
    private boolean isAvailable;

    public Car(int id, String model, double price)
    {
        this.id = id;
        this.model = model;
        this.price = price;
        this.isAvailable = true;
    }

    public int getId()
    {
        return id;
    }
    public String getModel()
    {
        return model;
    }
    public double getPrice()
    {
        return price;
    }
    public boolean isAvailable()
    {
        return isAvailable;
    }

    public void setAvailable(boolean available)
    {
        this.isAvailable = available;
    }

}