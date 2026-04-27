package entities;

import java.util.ArrayList;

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
