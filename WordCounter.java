import java.io.IOException;
import java.util.Scanner;
import java.util.*;
import java.util.stream.Collectors;
import java.nio.file.Files;
import java.nio.file.Paths;

public class WordCounter{
    public static void main(String[] args) throws IOException {
        //Scanner to take user input for the file path
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the path to your text file");
        String filePath = scanner.nextLine().trim();

        //Hashmap to store each unique word and its frequency
        Map<String, Integer> wordCount = new HashMap<>();

        //Read the file line-by-line to avoid memory issues with large files 
        Files.lines(Paths.get(filePath)).forEach(line -> {

            String lower = line.toLowerCase();
            //Replace all non-letter characters (except apostrophes) with spaces
            String cleaned = lower.replaceAll("[^a-z']", " ");
            //Split the cleaned line into individual words
            String[] rawTokens = cleaned.split("\\s+");

            //Loop over each word and update its frequency in Hashmap
            for(String word : rawTokens){
                if (!word.isEmpty()){
                    wordCount.put(word, wordCount.getOrDefault(word,0)+1);

                }
            }
        
        });

        //Sort the words by frequency in descending order
        List<Map.Entry<String,Integer>> sortedList = wordCount.entrySet().stream().sorted(Map.Entry.<String,Integer>
        comparingByValue(Comparator.reverseOrder())).collect(Collectors.toList());

        System.out.println("\n=== Top 10 Most Frequent Words ===");
        for(int i = 0 ; i< Math.min(10,sortedList.size()); i++){
            Map.Entry<String,Integer> entry = sortedList.get(i);
            System.out.printf("%d. %s : %d%n ", i+1 , entry.getKey() , entry.getValue());
        }

        System.out.println("\n=== Visual Representation (Bar Chart) ===");
        for(int i = 0 ; i< Math.min(10,sortedList.size()); i++){
            Map.Entry<String,Integer> entry = sortedList.get(i);
            String bar = "█".repeat(entry.getValue());
            System.out.printf("%-12s | %s %d%n", entry.getKey(), bar, entry.getValue());
        
        
        }
        
        
        
        
    }


    }
