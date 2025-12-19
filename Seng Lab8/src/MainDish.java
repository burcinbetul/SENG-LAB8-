public class MainDish extends Food {
    boolean spicy;

    public MainDish(String name,double price,boolean spicy){
        super(name, price);
        this.spicy = spicy;
    }

    public void describe(){
        System.out.println(getInfo());
        if(spicy){
            System.out.println("This main dish is spicy");
        }
        else{
            System.out.println("This main dish is not spicy");
        }
    }
}
