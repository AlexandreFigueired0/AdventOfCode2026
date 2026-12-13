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

    private static interface Instruction{
        Location getLocation() throws UnknowLocation;
    }

    private static class Location implements Instruction{
        private int position1;
        private int position2;
        private String name;

        private Location(int position1, int position2, String name){
            this.position1 = position1;
            this.position2 = position2;
            this.name = name;
        }

        @Override
        public Solution.Location getLocation() {
            return this;
        }
    }

    private static class RelativeFromLocation implements Instruction{
        private Location referenceLocation;
        private int position1Delta;
        private int position2Delta;
        private String name;


        private RelativeFromLocation(Location referenceLocation, int position1Delta, int position2Delta, String name){
            this.referenceLocation = referenceLocation;
            this.position1Delta = position1Delta;
            this.position2Delta = position2Delta;
            this.name = name;
        }


        @Override
        public Solution.Location getLocation() throws UnknowLocation {
            if (referenceLocation.position1 <= 0 || referenceLocation.position2 < 0) throw new UnknowLocation();

            return new Location(this.position1Delta + referenceLocation.position1 , this.position2Delta + referenceLocation.position2, this.name);
        }
    }

    private static class RelativeInBetweenLocation implements Instruction{
        private Location referenceLocation1;
        private Location referenceLocation2;
        private String name;


        private RelativeInBetweenLocation(Location referenceLocation1, Location referenceLocation2, String name){
            this.referenceLocation1 = referenceLocation1;
            this.referenceLocation2 = referenceLocation2;
            this.name = name;
        }

        @Override
        public Solution.Location getLocation() throws UnknowLocation {
            if (referenceLocation1.position1 <= 0 || referenceLocation1.position2 < 0) throw new UnknowLocation("Location " + referenceLocation1.name + " is unkown");
            if (referenceLocation2.position1 <= 0 || referenceLocation2.position2 < 0) throw new UnknowLocation("Location " + referenceLocation2.name + " is unkown");

            return new Location((referenceLocation1.position1 + referenceLocation2.position1) / 2  , (referenceLocation1.position2 + referenceLocation2.position2) / 2, this.name);
        }
    }

    private static List<Instruction> readInputs(File inputFile){
        List<Instruction> parsedInput = new ArrayList<>();

        try (Scanner sc = new Scanner(inputFile)) {
            while (sc.hasNextLine()) {
                String instructionString = sc.nextLine();
                String[] splittedInstructionString = instructionString.split(" ");
                String locationName = splittedInstructionString[0];

                if (instructionString.contains("at")) {
                    String[] locationUnparsed = splittedInstructionString[3].split(",");
                    int position1 = Integer.parseInt(locationUnparsed[0]);
                    int position2 = Integer.parseInt(locationUnparsed[1]);
                    parsedInput.add(new Location(position1, position2, locationName));
                }
                else if (instructionString.contains("from")) {
                    String[] locationDeltasUnparsed = splittedInstructionString[2].split(",");
                    int position1Delta = Integer.parseInt(locationDeltasUnparsed[0]);
                    int position2Delta = Integer.parseInt(locationDeltasUnparsed[1]);
                    String referenceLocationName = splittedInstructionString[3];
                    parsedInput.add(new Location(position1, position2, locationName));
                }

            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found " + inputFile.getName());
        }

        return parsedInput;
    }

    // RECURSION: eg: Locaiton between F and C
    // getLocation(Shovel)  -> getLocation(C) + getLocation(F) / 2 -> 

    public static void main(String[] args) {

        File inputFile = new File("input.txt");

        List<Instruction> parsedInput = readInputs(inputFile);
        
    }
}

