public class Drink extends Food {
    boolean cold;
    public Drink(String name,double price,boolean cold){
        super(name, price);
        this.cold = cold;
    }
    public void describe(){
        System.out.println(getInfo());
        if(cold){
            System.out.println("THis drink is cold");
        }
        else{
            System.out.println("This drink is not cold");
        }
    }

}
