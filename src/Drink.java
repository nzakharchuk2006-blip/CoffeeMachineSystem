public class Drink {

    private int drinkId;
    private String name;
    private double price;
    private int portions;
    private String description;

    public Drink() {
    }

    public Drink(int drinkId, String name, double price, int portions, String description) {
        this.drinkId = drinkId;
        this.name = name;
        this.price = price;
        this.portions = portions;
        this.description = description;
    }

    public int getDrinkId() {
        return drinkId;
    }

    public void setDrinkId(int drinkId) {
        this.drinkId = drinkId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getPortions() {
        return portions;
    }

    public void setPortions(int portions) {
        this.portions = portions;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void addPortions(int count) {
        if (count > 0) {
            portions += count;
        }
    }

    public boolean decreasePortion() {
        if (portions > 0) {
            portions--;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "Напій: " + name +
                ", ціна: " + price + " грн" +
                ", порцій: " + portions +
                ", опис: " + description;
    }
}