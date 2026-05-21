import java.util.ArrayList;

public class Restaurant{
  public String restaurantId;
  public String name;
  public String location;
  public ArrayList<MenuItem> menu;

  public Restaurant(String restaurantId, String name, String location) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.location = location;
        this.menu = new ArrayList<>();
    }
  public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

}