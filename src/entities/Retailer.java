package entities;

import java.util.ArrayList;
import patterns.observer.Observer;

public class Retailer extends User implements Observer {

    private ArrayList<Order> orders;

    public Retailer() {
        super();
        this.orders = new ArrayList<>();
    }

    public Retailer(String name, String email, String password, ArrayList<Order> orders) {
        super(name, email, password);
        this.orders = orders;
    }

    public void update(String eventMessage) {
        System.out.println(eventMessage);
    }
}
