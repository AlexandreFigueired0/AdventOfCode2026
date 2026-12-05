import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Solution{

    public static final String COLORS = "roygbv";
    public static final List<String> LIST_COLORS= List.of(COLORS.split(""));

    public static List<String> readInput(File file) {
        List<String> input = new ArrayList<>();
        try (Scanner sc = new Scanner(file)) {
            while(sc.hasNext()){
                input = List.of(sc.next().split(""));
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + file.getName());
            e.printStackTrace();
        }

        return input;
    }

    public static int getTotalDistanceTraveled(List<String> robotProgram){  
        int totalDistanceTraveled = 0;

        int currentColorListIndex = 0;        
        for(String c : robotProgram){
            String currentWaypoint = LIST_COLORS.get(currentColorListIndex);
            totalDistanceTraveled += getDistanceBetweenWaypoints(currentWaypoint, c);
            currentColorListIndex = LIST_COLORS.indexOf(c);
        }

        return totalDistanceTraveled;
    }

    private static int getDistanceBetweenWaypoints(String waypoint1, String waypoint2) {
        int waypoint1Index = LIST_COLORS.indexOf(waypoint1);
        int waypoint2Index = LIST_COLORS.indexOf(waypoint2);


        
        return waypoint2Index - waypoint1Index > 0 ? waypoint2Index - waypoint1Index : waypoint2Index - waypoint1Index + LIST_COLORS.size();
    }

    private static Map<String, Integer> getWaypointCount(List<String> waypoints){
        Map<String, Integer> counter = new HashMap<>();
        
        for (String waypoint : waypoints) {
            int currentCount = counter.getOrDefault(waypoint, 0);
            counter.put(waypoint, currentCount + 1);
        }

        return counter;
    }


    private static List<String> getHighestTravelDistanceCommand(List<String> input) {
        List<String> highestTravelDistanceCommand = new ArrayList<>();
        String currentWaypoint = LIST_COLORS.get(0);
        Map<String, Integer> waypointCounter = getWaypointCount(input);

        while (waypointCounter.size() > 0) {
            int highestTravelDistance = 0;
            String selectedWaypoint = waypointCounter.keySet().iterator().next();
            
            for (String candidateWaypoint : waypointCounter.keySet()) {
                int currentDistance = getDistanceBetweenWaypoints(currentWaypoint, candidateWaypoint);

                if(currentDistance > highestTravelDistance){
                    highestTravelDistance = currentDistance;
                    selectedWaypoint = candidateWaypoint;
                }
            }
            
            highestTravelDistanceCommand.add(selectedWaypoint);
            waypointCounter.put(selectedWaypoint, waypointCounter.get(selectedWaypoint) - 1);
            if (waypointCounter.get(selectedWaypoint) == 0) {
                waypointCounter.remove(selectedWaypoint);
            }
            currentWaypoint = selectedWaypoint;
        }


        return highestTravelDistanceCommand;
    }

    // I know I can get the distance directly on the other function, this just felt to clean not to do.
    public static int getHighestTravelDistance(List<String> input) {
        return getTotalDistanceTraveled(getHighestTravelDistanceCommand(input));
    }

    public static void main(String[] args) {
        File inputFile = new File("input.txt");
        List<String> input = readInput(inputFile);

        int part1 = getTotalDistanceTraveled(input);

        System.out.println("Part1: " + part1);

        int part2 = getHighestTravelDistance(input);

        System.out.println("Part2: " + part2);

        
    }

}