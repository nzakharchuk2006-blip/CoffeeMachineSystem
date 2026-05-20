public class Main {

    public static void main(String[] args) {

        CoffeeMachine coffeeMachine = new CoffeeMachine(1, "Хол університету");

        Drink espresso = new Drink(
                1,
                "Еспресо",
                35.0,
                10,
                "Міцна чорна кава без молока"
        );

        Drink americano = new Drink(
                2,
                "Американо",
                40.0,
                8,
                "Чорна кава з додаванням гарячої води"
        );

        Drink cappuccino = new Drink(
                3,
                "Капучино",
                55.0,
                5,
                "Кава з молоком і молочною пінкою"
        );

        Ingredient coffeeBeans = new Ingredient(1, "Кавові зерна", 1000, "г");
        Ingredient milk = new Ingredient(2, "Молоко", 5, "л");
        Ingredient sugar = new Ingredient(3, "Цукор", 1000, "г");

        coffeeMachine.addDrink(espresso);
        coffeeMachine.addDrink(americano);
        coffeeMachine.addDrink(cappuccino);

        coffeeMachine.addIngredient(coffeeBeans);
        coffeeMachine.addIngredient(milk);
        coffeeMachine.addIngredient(sugar);

        User user = new User(1, "Захарчук Анастасія", 120.0);

        Admin admin = new Admin(1, "Петренко Олена");

        System.out.println("Інформація про кава-машину:");
        System.out.println(coffeeMachine);

        System.out.println("\nІнформація про користувача:");
        System.out.println(user);

        System.out.println("\nСписок доступних напоїв:");
        coffeeMachine.showAvailableDrinks();

        System.out.println("\nПоповнення запасів адміністратором:");
        admin.refillDrink(cappuccino, 3);
        admin.refillIngredient(milk, 2);

        System.out.println("\nКупівля напоїв користувачем:");
        Purchase purchase1 = coffeeMachine.buyDrink(user, cappuccino);
        Purchase purchase2 = coffeeMachine.buyDrink(user, americano);

        System.out.println("\nСписок покупок користувача:");
        for (Purchase purchase : user.getPurchases()) {
            System.out.println(purchase);
        }

        System.out.println("\nБаланс користувача після покупок:");
        System.out.println(user);

        System.out.println("\nДоступні напої після покупок:");
        coffeeMachine.showAvailableDrinks();
    }
}
