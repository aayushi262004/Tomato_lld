import java.util.ArrayList;
public class RestaurantManager{
  private static RestaurantManager instance;
  private ArrayList<Restaurant> restaurants;
  private RestaurantManager(){
    this.restaurants = new ArrayList<>();
  }
  public static RestaurantManager getInstance(){
    if(instance == null){
      instance = new RestaurantManager();
    }
    return instance;
  }
  public void addRestaurant(Restaurant restaurant){
    restaurants.add(restaurant);
  }
  public ArrayList<Restaurant> searchByLocation(String location){
    ArrayList<Restaurant> result = new ArrayList<>();
    for(Restaurant r: restaurants){
      if(r.location.equalsIgnoreCase(location)){
        result.add(r);
      }
    }
  return result;
  }
  public ArrayList<Restaurant> getAllRestaurants() {
    return restaurants;
  }
  public ArrayList<Restaurant> searchByMenuItem(String itemName) {
    ArrayList<Restaurant> result = new ArrayList<>();
    for (Restaurant r : restaurants) {
        for (MenuItem item : r.menu) {
            if (item.name.equalsIgnoreCase(itemName)) {
                result.add(r);
                break;
            }
        }
    }
    return result;
}
}