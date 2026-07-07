public class Customer {
    private String _name;
    private int _id;

    public Customer(String name , int id){
    setId(id);
    setName(name);
    }
    public void setName(String name){
        _name=name;
    }
    public void setId(int id ){ _id=id;}
    public String getName(){return _name;}
    public int getId(){return _id;}

    public void viewMenu(Menu menu){
    menu.displayItems();
    }
    public Order placeOrder(){
        Order newOrder = new Order( this);
        return newOrder;
    }
}
