
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create locations
        Location railway = new Location("Railway Station");
        Location sitabuldi = new Location("Sitabuldi");
        Location dharampeth = new Location("Dharampeth");
        Location airport = new Location("Airport");
        Location medical = new Location("Medical Square");

        // Create city map
        CityMap city = new CityMap();

        // Add locations
        city.addLocation(railway);
        city.addLocation(sitabuldi);
        city.addLocation(dharampeth);
        city.addLocation(airport);
        city.addLocation(medical);

        // Add roads with distances in kilometres
        city.addRoad(new Road(railway, sitabuldi, 3));
        city.addRoad(new Road(railway, medical, 4));
        city.addRoad(new Road(sitabuldi, dharampeth, 2));
        city.addRoad(new Road(medical, dharampeth, 1));
        city.addRoad(new Road(dharampeth, airport, 5));
        city.addRoad(new Road(sitabuldi, airport, 8));

        // Display available locations
        System.out.println("===== SAFEROUTE =====");
        System.out.println("Available Locations:");

        System.out.println("1. Railway Station");
        System.out.println("2. Sitabuldi");
        System.out.println("3. Dharampeth");
        System.out.println("4. Airport");
        System.out.println("5. Medical Square");

        // Get source and destination
        System.out.print("\nEnter starting location number: ");
        int start = sc.nextInt();

        System.out.print("Enter destination number: ");
        int end = sc.nextInt();

        Location[] locations = {
            railway, sitabuldi, dharampeth, airport, medical
        };

        // Validate user input
        if (start < 1 || start > 5 || end < 1 || end > 5) {
            System.out.println("Invalid location selection!");
        }
        else if (start == end) {
            System.out.println("Starting point and destination are the same!");
        }
        else {

            RouteFinder finder = new RouteFinder(city);

            finder.findShortestRoute(
                locations[start - 1],
                locations[end - 1]
            );
        }

        sc.close();
    }
}
