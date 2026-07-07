public class MenuItem {
    private double _price;
    private String _name;

    public MenuItem(String name , double price){
        setName(name);
        setPrice(price);
    }

    public double getPrice(){
        return _price;
    }
    public String getName(){
        return _name;
    }
    public void setName(String name){
        _name=name;
    }
    public void setPrice(double price){
        _price=price;
    }
}
