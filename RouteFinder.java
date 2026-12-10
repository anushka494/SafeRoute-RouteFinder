
import java.util.*;

public class RouteFinder {

    private CityMap cityMap;

    public RouteFinder(CityMap cityMap) {
        this.cityMap = cityMap;
    }

    public void findShortestRoute(Location source, Location destination) {

        Map<Location, Double> distances = new HashMap<>();
        Map<Location, Location> previous = new HashMap<>();

        PriorityQueue<Location> queue = new PriorityQueue<>(
            Comparator.comparingDouble(
                location -> distances.getOrDefault(location, Double.MAX_VALUE)
            )
        );

        for (Location location : cityMap.getRoadNetwork().keySet()) {
            distances.put(location, Double.MAX_VALUE);
        }

        distances.put(source, 0.0);
        queue.add(source);

        while (!queue.isEmpty()) {

            Location current = queue.poll();

            if (current.equals(destination)) {
                break;
            }

            for (Road road : cityMap.getRoadNetwork().get(current)) {

                if (road.isBlocked()) {
                    continue;
                }

                Location neighbor = road.getEnd();

                double newDistance =
                    distances.get(current) + road.getDistance();

                if (newDistance < distances.get(neighbor)) {

                    distances.put(neighbor, newDistance);
                    previous.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }

        if (distances.get(destination) == Double.MAX_VALUE) {
            System.out.println("No available route found!");
            return;
        }

        List<Location> path = new ArrayList<>();

        Location current = destination;

        while (current != null) {
            path.add(current);
            current = previous.get(current);
        }

        Collections.reverse(path);

        System.out.println("\nShortest Route:");

        for (Location location : path) {
            System.out.print(location.getLocationName());

            if (location != destination) {
                System.out.print(" -> ");
            }
        }

        System.out.println("\nTotal Distance: "
            + distances.get(destination) + " km");
    }
}

