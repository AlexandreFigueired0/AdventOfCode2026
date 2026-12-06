import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Solution{

    public static final String TREE_SYMBOL = "#";
    public static final String GROUND_SYMBOL = ".";

    public static List<List<String>> readInput(File inputFile) {
        List<List<String>> parsedInput = new ArrayList<>();

        try (Scanner sc = new Scanner(inputFile)) {
            while (sc.hasNext()) {
                parsedInput.add(List.of(sc.next().split("")));
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + inputFile.getName());
            e.printStackTrace();
        }

        return parsedInput;
    }

    // These are the positions of a valid square
    // 01 04
    // 31 34
    private static boolean makesSquare(List<Integer> position1, List<Integer> position2, List<List<String>> map) {
        // We can jump straight to the row that would make the side equal (squares must have all sides equal)
        int length = position2.get(1) - position1.get(1);
        int candidateRow = position1.get(0) + length;

        if (candidateRow >= map.size()) return false;

        String candidateBottomLeftCornerPosition = map.get(candidateRow).get(position1.get(1));
        String candidateBottomRightCornerPosition = map.get(candidateRow).get(position2.get(1));

        boolean makesSquare = candidateBottomLeftCornerPosition.equals(TREE_SYMBOL) && candidateBottomRightCornerPosition.equals(TREE_SYMBOL);

        return makesSquare;
    }

    public static int countSquares(List<List<String>> map){
        int numSquares = 0;

        for (int row = 0; row < map.size(); row++) {
            for (int col = 0; col < map.get(row).size(); col++) {
                String position1 = map.get(row).get(col);
                if (position1.equals(GROUND_SYMBOL)) continue;
                
                for (int col2 = col+1; col2 < map.get(row).size(); col2++) {
                    String position2 = map.get(row).get(col2);
                    if (position2.equals(GROUND_SYMBOL)) continue;

                    numSquares = makesSquare(List.of(row, col), List.of(row, col2), map) ? numSquares + 1 : numSquares;
                }
            }
        }

        return numSquares;
    }


    public static void main(String[] args) {
        File inputFile = new File("input.txt");

        List<List<String>> treeMap = readInput(inputFile);

        int numSquares = countSquares(treeMap);

        System.out.println("Part1: " + numSquares);
    }
}