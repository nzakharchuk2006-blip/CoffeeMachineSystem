public class Admin {

    private int adminId;
    private String fullName;

    public Admin() {
    }

    public Admin(int adminId, String fullName) {
        this.adminId = adminId;
        this.fullName = fullName;
    }

    public int getAdminId() {
        return adminId;
    }

    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void refillDrink(Drink drink, int portions) {
        drink.addPortions(portions);
        System.out.println("Адміністратор " + fullName +
                " поповнив напій \"" + drink.getName() +
                "\" на " + portions + " порцій.");
    }

    public void refillIngredient(Ingredient ingredient, double quantity) {
        ingredient.addQuantity(quantity);
        System.out.println("Адміністратор " + fullName +
                " поповнив інгредієнт \"" + ingredient.getName() +
                "\" на " + quantity + " " + ingredient.getUnit() + ".");
    }

    @Override
    public String toString() {
        return "Адміністратор: " + fullName;
    }
}