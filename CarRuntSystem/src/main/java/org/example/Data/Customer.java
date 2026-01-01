package org.example.Data;
public class Customer
{
    private String name;
    private String phone;
    private String password;

    public Customer(String name, String phone, String password )
    {
        this.name = name;
        this.phone = phone;
        this.password = password;
    }

    public String getName()
    {
        return name;
    }
    public String getPhone()
    {
        return phone;
    }

    public String getPassword()
    {
        return password;
    }
}