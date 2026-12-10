package exercise1;

import java.util.*;

public class ScoreSummary {
    public static void main(String[] args) {
        System.out.println("Hellow world");
        final int[] arr = {3, 2};
        arr[0] = 102;
        // arr = {2321, 2324};  -> not allowed
        System.out.println(arr[0] + " " + arr[1]);

    }
    /*
    Implement Double average(List<String> scores) in a 
    ScoreSummary class. Trim each entry, accept only digits 
    0 through 9 representing a score from 0 to 100, and skip 
    invalid entries, including null. Return null when no valid 
    score remains.
     */
    public static Double average(List<String> scores){
        var count = 0;
        double sum = 0;
        for(String score: scores){
            if(score != null) {
                String trimmed = score.trim();
                if(trimmed.matches("[0-9]+")){
                    int value = 0;
                    try {
                        value = Integer.parseInt(trimmed);
                    } catch (NumberFormatException e) {
                        continue;
                    }
                    if(value>100 || value<0) continue;
                    sum += value;
                    count++;    
                }
            }
        }
        if(count==0) return null;

        return sum/count;
    }
}
