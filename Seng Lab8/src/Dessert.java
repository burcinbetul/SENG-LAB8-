public class Dessert extends Food {
    boolean containsSugar;

    public Dessert(String name,double price,boolean containsSugar){
        super(name, price);
        this.containsSugar = containsSugar;
    }

    public void describe(){
        System.out.println(getInfo());
        if(containsSugar){
            System.out.println("This desert contains sugar.");
        }
        else{
            System.out.println("This desert is sugar free");
        }
    }

}
