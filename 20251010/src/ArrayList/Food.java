package ArrayList;

public class Food {
    private String name;
    private double price;
    private String dese;

    public Food(){

    }

    public Food(String name,double price,String dese){
        this.name = name;
        this.price = price;
        this.dese = dese;
    }

    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }

    public double getPrice(){
        return this.price;
    }
    public void setPrice(double price){
        this.price = price;
    }

    public String getDese(){
        return this.dese;
    }
    public void setDese(String dese){
        this.dese = dese;
    }
}
