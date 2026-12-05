import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Solution {
    
    public static List<Integer> readInput(File file) {
        List <Integer> result = new ArrayList<>();

        try (Scanner myReader = new Scanner(file)) {
        while (myReader.hasNextLine()) {
            String data = myReader.nextLine();
            result.add(Integer.parseInt(data));
        }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + file.getName());
            e.printStackTrace();
        }

        return result;

    }

    public static List<Integer> findThreeMostCommonNumbers(List<Integer> numbers) {
        Map<Integer,Integer> ocurrences = getNumberOccurencesMap(numbers);

        return ocurrences.entrySet().stream()
            .sorted((e1 , e2) -> e2.getValue() - e1.getValue())
            .limit(3)
            .map(entry -> entry.getKey())
            .collect(Collectors.toList());
    }

    public static List<Integer> findThreeLeastCommonNumbers(List<Integer> numbers) {
        Map<Integer,Integer> ocurrences = getNumberOccurencesMap(numbers);

        return ocurrences.entrySet().stream()
            .sorted((e1 , e2) -> e1.getValue() - e2.getValue())
            .limit(3)
            .map(entry -> entry.getKey())
            .collect(Collectors.toList());
    }

    public static Map<Integer, Integer> getNumberOccurencesMap(List<Integer> numbers){
        Map<Integer, Integer> ocurrences = new HashMap<Integer,Integer>();

        for (Integer num : numbers) {
            int currentOcurrnces = ocurrences.getOrDefault(num, 0);
            ocurrences.put(num, currentOcurrnces+1);
        }

        return ocurrences;
    }

    public static void main(String[] args){
        File file = new File("input.txt");

        List<Integer> input = readInput(file);

        List<Integer> threeMostCommoIntegers = findThreeMostCommonNumbers(input);
        List<Integer> threeLeastCommIntegers = findThreeLeastCommonNumbers(input);

        int part1Answer = threeMostCommoIntegers.stream()
            .reduce(1, (acc, x) -> acc * x);
        System.out.println("Part1 " + part1Answer);
        
        int part2Answer = threeLeastCommIntegers.stream()
            .reduce(1, (acc, x) -> acc * x);
        System.out.println("Part2 " + part2Answer);


    }

}