package Models;

public class Violation {
    
    private String name,desc;
    private double fee;
    public Violation() {
    }

    public Violation(String name,String desc, double fee) {
        this.name = name;
        this.desc = desc;
        this.fee = fee;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

}
