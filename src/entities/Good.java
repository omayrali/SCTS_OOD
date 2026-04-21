/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

/**
 *
 * @author Omayr
 */
public class Good {

    private int goodId;
    private String name;
    private float price;

    public Good(String name, float price) {

        this.name = name;
        this.price = price;
    }

    public Good(int goodId) {
        this.goodId = goodId;
    }

    public int getGoodId() {
        return goodId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }
}
