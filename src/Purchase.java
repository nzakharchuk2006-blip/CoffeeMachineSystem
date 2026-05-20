import java.time.LocalDate;

public class Purchase {

    private int purchaseId;
    private User user;
    private Drink drink;
    private double price;
    private LocalDate purchaseDate;

    public Purchase() {
    }

    public Purchase(int purchaseId, User user, Drink drink, double price) {
        this.purchaseId = purchaseId;
        this.user = user;
        this.drink = drink;
        this.price = price;
        this.purchaseDate = LocalDate.now();
    }

    public int getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(int purchaseId) {
        this.purchaseId = purchaseId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Drink getDrink() {
        return drink;
    }

    public void setDrink(Drink drink) {
        this.drink = drink;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(LocalDate purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    @Override
    public String toString() {
        return "Покупка №" + purchaseId +
                ": користувач " + user.getFullName() +
                " купив(ла) напій \"" + drink.getName() +
                "\" за " + price + " грн" +
                ", дата: " + purchaseDate;
    }
}