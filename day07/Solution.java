import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Solution {

    static class UnknowLocation extends Exception {
      public UnknowLocation() {}

      // Constructor that accepts a message
      public UnknowLocation(String message) {
         super(message);
      }
    }

    private static class Location {
        private int position1;
        private int position2;
        private String name;

        private Location(int position1, int position2, String name){
            this.position1 = position1;
            this.position2 = position2;
            this.name = name;
        }

        @Override
        public String toString() {
            return name + ":" + " " + position1 + "," + position2;
        }
    }

    private static List<String> readInputs(File inputFile){
        List<String> input = new ArrayList<>();

        try (Scanner sc = new Scanner(inputFile)) {
            while (sc.hasNextLine()) {
                input.add(sc.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found " + inputFile.getName());
        }
        return input;
    }



    // RECURSION: eg: Locaiton between F and C
    // getLocation(Shovel)  -> getLocation(C) + getLocation(F) / 2 -> 

    public static void main(String[] args) {

        File inputFile = new File("input.txt");

        List<String> parsedInput = readInputs(inputFile);

        Location shovel = findLocation("SHOVEL", parsedInput);

        System.out.println(shovel);
        
    }



    public static Location findLocation(String locationName, List<String> instructions) {
        String locationInstruction = "";
        Location res = null;
        try {
            locationInstruction = findLocationIntructions(locationName, instructions);
        } catch (Exception e) {
            System.err.println("Couldn't find instruction for location: " + locationName);
            e.printStackTrace();
        }

        String[] splittedInstructionString = locationInstruction.split(" ");
        if (locationInstruction.contains("at")) {
            String[] locationUnparsed = splittedInstructionString[3].split(",");
            int position1 = Integer.parseInt(locationUnparsed[0]);
            int position2 = Integer.parseInt(locationUnparsed[1]);
            res = new Location(position1, position2, locationName);
        }
        else if (locationInstruction.contains("from")) {
            String[] locationDeltasUnparsed = splittedInstructionString[2].split(",");
            int position1Delta = Integer.parseInt(locationDeltasUnparsed[0]);
            int position2Delta = Integer.parseInt(locationDeltasUnparsed[1]);
            String referenceLocationName = splittedInstructionString[4];
            Location referenceLocation = findLocation(referenceLocationName, instructions);

            res = new Location(referenceLocation.position1 + position1Delta, referenceLocation.position2 + position2Delta, locationName);
        }
        else { // between
            String referenceLocation1Name = splittedInstructionString[3];
            String referenceLocation2Name = splittedInstructionString[5];
            Location referenceLocation1 = findLocation(referenceLocation1Name, instructions);
            Location referenceLocation2 = findLocation(referenceLocation2Name, instructions);

            res = new Location((referenceLocation1.position1 + referenceLocation2.position1) / 2, 
                                (referenceLocation1.position2 + referenceLocation2.position2) / 2, locationName);
        }

        return res;
        
    }



    private static String findLocationIntructions(String locationName, List<String> instructions) throws Exception {
        for (String instruction : instructions) {
            String currentInstruction = instruction.split(" ")[0];
            if (currentInstruction.equals(locationName)) {
                return instruction;
            }
        }

        throw new Exception("Unknow location name " + locationName);
    }
}

