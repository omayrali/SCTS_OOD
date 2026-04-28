package entities;

public class RawMaterial {

    private int materialId;
    private String name;
    private float price;
    private int quantity;

    public RawMaterial() {
        this.materialId = 0;
        this.name = "";
        this.price = 0.0f;
        this.quantity = 0;
    }

    public RawMaterial(String name, float price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public RawMaterial(int materialId) {
        this.materialId = materialId;
    }

    public int getMaterialId() {
        return materialId;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
