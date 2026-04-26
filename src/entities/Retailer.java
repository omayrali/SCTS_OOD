/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.util.ArrayList;

/**
 *
 * @author Omayr
 */
public class Retailer extends User {

    private ArrayList<Order> orders;
    
    public Retailer(String name, String email, String password, ArrayList<Order> orders) {
        super(name, email, password);
        this.orders = orders;
    }

    void update() {
        // TODO
    }
}
