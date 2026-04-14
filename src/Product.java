import java.io.Serializable;

public class Product implements Serializable {
    private String name;
    private String description;
    private String ID;
    private double cost;

    public Product(String ID, String name, String description, double cost) {
        this.ID = ID;
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getID() { return ID; }
    public double getCost() { return cost; }

    public String toRandomAccessFormat() {
        return padString(ID, 6) +
                padString(name, 35) +
                padString(description, 75);
    }

    private String padString(String data, int length) {
        if (data.length() > length) {
            return data.substring(0, length);
        }
        return String.format("%-" + length + "s", data);
    }
}