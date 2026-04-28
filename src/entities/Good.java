package entities;

public class Good {

    private int goodId;
    private String name;
    private float price;
    private String inspectionDate;
    private String inspectionResult;

    public Good() {
        this.goodId = 0;
        this.name = "";
        this.price = 0.0f;
        this.inspectionDate = "";
        this.inspectionResult = "";
    }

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

    public String getInspectionDate() {
        return inspectionDate;
    }

    public void setInspectionDate(String inspectionDate) {
        this.inspectionDate = inspectionDate;
    }

    public String getInspectionResult() {
        return inspectionResult;
    }

    public void setInspectionResult(String inspectionResult) {
        this.inspectionResult = inspectionResult;
    }
}
