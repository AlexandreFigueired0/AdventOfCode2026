import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Solution{

    public static List<String> readInput(File file){
        List<String> parsedInput = new ArrayList<>();
        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNext()) {
                String operation = sc.next();
                parsedInput.add(operation.substring(1, operation.length()-1));
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + file.getName());
            e.printStackTrace();
        }

        return parsedInput;
    }

    public static int getSumofReacheableNumberWithThreeCommands(List<String> commands){
        int result = 0;
        Set<Integer> seen = new HashSet<>();

        List<List<String>> threeComandCombinations = getCommandCombinations(commands, 3); // max is three for part1


        for (List<String> command : threeComandCombinations) {
            int commandResult = processCommand(command); 
            if (!seen.contains(commandResult)) {
                result += commandResult;
                seen.add(commandResult);
            }
        }

        return result;
    }

    private static int processCommand(List<String> command) {
        int result = 0;

        for (String operation : command) {
            
            if (operation.contains("*")) { // *A
                result *= Integer.parseInt(operation.substring(1));
            } else if (operation.contains("/")) { // /A
                result /= Integer.parseInt(operation.substring(1));
            } else if (operation.contains("->")) {// A->B
                String[] parsedOperation = operation.split("->");
                String target = parsedOperation[0];
                String replacement = parsedOperation[1];

                result = Integer.parseInt(String.valueOf(result).replace(target, replacement));
            } else if (operation.equals("oct")) {
                result = Integer.parseInt(Integer.toOctalString(result));
            } else if (operation.equals("bksp")) {
                result /= 10;
            } else {
                result = result * 10 + Integer.parseInt(operation);
            }
        }
        return result;
    }
    // [9] [*9] [/2] [1->9] [oct] [bksp]
    private static List<List<String>> getCommandCombinations(List<String> commands, int maxCombinationSize) {
        List<List<String>> result = new ArrayList<>();
        generateCombinations(commands, maxCombinationSize, new ArrayList<String>(), result);
        return result;
    }

    private static void generateCombinations(List<String> commands, int maxCombinationSize,
            List<String> current, List<List<String>> result) {
                if (current.size() > maxCombinationSize) return;

                result.add(current);

                for (String command : commands) {
                    List<String> updatedCurrent = new ArrayList<>();
                    updatedCurrent.addAll(current);
                    updatedCurrent.add(command);
                    generateCombinations(commands, maxCombinationSize, updatedCurrent, result);
                }
    }

    public static void main(String[] args) {
        File inputFile = new File("input.txt");

        List<String> parsedInput = readInput(inputFile);

        int part1 = getSumofReacheableNumberWithThreeCommands(parsedInput);

        System.out.println("Part1: " + part1);
        
    }
}