
import java.util.*;

public class CityMap {

    private Map<Location, List<Road>> roadNetwork;

    public CityMap() {
        roadNetwork = new HashMap<>();
    }

    public void addLocation(Location location) {
        roadNetwork.putIfAbsent(location, new ArrayList<>());
    }

    public void addRoad(Road road) {

        Location start = road.getStart();
        Location end = road.getEnd();

        if (!roadNetwork.containsKey(start) ||
            !roadNetwork.containsKey(end)) {

            throw new IllegalArgumentException(
                "Both locations must be added first!"
            );
        }

        roadNetwork.get(start).add(road);

        Road reverseRoad = new Road(
            end, start, road.getDistance()
        );

        roadNetwork.get(end).add(reverseRoad);
    }

    public Map<Location, List<Road>> getRoadNetwork() {
        return roadNetwork;
    }
}
