// List Example

import java.util.*;

public class StudentResults{
    public static void main(String[] args){
        List<Integer> results = new ArrayList<>();

        // Adding items into the list
        Collections.addAll(results, 72,35,88,-1,72,60,95);
        System.out.println("Original Results: "+ results);

        // Getting by index
        System.out.println("First Score: "+results.get(0));


        // Update and remove

        results.set(1,45);  // updating the existing value
        results.remove(Integer.valueOf(-1));  // Removing the value from the list

        System.out.println("After changes: "+results);

        // loops

        System.out.print("Each score: ");
        for(int result:results){
            System.out.print(result+" ");
        }

        System.out.println();


        // Sort Highest first
        results.sort(Comparator.reverseOrder());
        System.out.println("Sorted: "+results);


        //Filter and Transform

        List<Integer> passWithBonus = results.stream()
                .filter(r -> r >= 40)
                .map(r -> Math.min(r+5,100))
                .toList();

         System.out.println("Pass + Bonus: "+passWithBonus);

         // Remove Duplicate 

         List<Integer> unique = results.stream().distinct().toList();

         System.out.println("Unique: "+unique);
         if(unique.size() >= 2){
            System.out.println("Second highest: "+unique.get(1));
         } else {
            System.out.println("No second highest score..");
         }


        
        
        
    }
}