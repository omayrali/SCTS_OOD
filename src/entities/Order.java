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
public class Order {

    private int orderId;
    private String orderDate;
    private ArrayList<Good> goods;
    private Retailer retailer;

    public Order(String orderDate, ArrayList<Good> goods, Retailer retailer) {
        this.orderDate = orderDate;
        this.goods = goods;
        this.retailer = retailer;

    }

    public Order(int orderId) {
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate;
    }

    public ArrayList<Good> getGoods() {
        return goods;
    }

    public void setGoods(ArrayList<Good> goods) {
        this.goods = goods;
    }
    public Retailer getRetailer() {
        return retailer;
    }

    public void setRetailer(Retailer retailer) {
        this.retailer = retailer;
    }

    public void placeOrder(Good good) {
        if (goods == null) {
            goods = new ArrayList<>();
        }
        goods.add(good);
    }
}
