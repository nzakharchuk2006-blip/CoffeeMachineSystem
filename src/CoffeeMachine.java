import java.util.ArrayList;
import java.util.List;

public class CoffeeMachine {

    private int machineId;
    private String location;
    private List<Drink> drinks;
    private List<Ingredient> ingredients;
    private int nextPurchaseId;

    public CoffeeMachine() {
        this.drinks = new ArrayList<>();
        this.ingredients = new ArrayList<>();
        this.nextPurchaseId = 1;
    }

    public CoffeeMachine(int machineId, String location) {
        this.machineId = machineId;
        this.location = location;
        this.drinks = new ArrayList<>();
        this.ingredients = new ArrayList<>();
        this.nextPurchaseId = 1;
    }

    public int getMachineId() {
        return machineId;
    }

    public void setMachineId(int machineId) {
        this.machineId = machineId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<Drink> getDrinks() {
        return drinks;
    }

    public void setDrinks(List<Drink> drinks) {
        this.drinks = drinks;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<Ingredient> ingredients) {
        this.ingredients = ingredients;
    }

    public void addDrink(Drink drink) {
        drinks.add(drink);
    }

    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }

    public void showAvailableDrinks() {
        System.out.println("Доступні напої у кава-машині:");
        for (Drink drink : drinks) {
            System.out.println(drink);
        }
    }

    public Purchase buyDrink(User user, Drink drink) {
        if (drink.getPortions() <= 0) {
            System.out.println("Напій \"" + drink.getName() + "\" недоступний. Порції закінчилися.");
            return null;
        }

        if (user.getBalance() < drink.getPrice()) {
            System.out.println("Недостатньо коштів для купівлі напою \"" + drink.getName() + "\".");
            return null;
        }

        user.withdrawMoney(drink.getPrice());
        drink.decreasePortion();

        Purchase purchase = new Purchase(nextPurchaseId, user, drink, drink.getPrice());
        nextPurchaseId++;

        user.addPurchase(purchase);

        System.out.println("Покупка виконана успішно: " + drink.getName());

        return purchase;
    }

    @Override
    public String toString() {
        return "Кава-машина №" + machineId +
                ", місце розташування: " + location;
    }
}