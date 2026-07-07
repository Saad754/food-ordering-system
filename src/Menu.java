import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private List<MenuItem> items = new ArrayList<>();
    public void addItem(MenuItem item){
        items.add(item);
    }
    public void displayItems(){
        for (int i = 1 ; i<= items.size();i++){
            System.out.println(i + "- Name : " + items.get(i-1).getName() + " Price : "+ items.get(i-1).getPrice());
        }
    }
    public MenuItem getItem(int index){
        return items.get(index);
    }
}
