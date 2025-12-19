//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MainDish mainDish = new MainDish("Kebab",120.0,true);
        Dessert dessert = new Dessert("Baklava",60.0,true);
        Drink drink = new Drink("Ayran",20.0,false);

        mainDish.describe();
        System.out.println();

        dessert.describe();
        System.out.println();
        drink.describe();

    }
}