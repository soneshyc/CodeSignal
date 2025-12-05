package CodeSignal;
import java.util.HashMap;
import java.util.Map;

class HashMapDataAggregation {
    public static void main(String[] args) {
        // Creating a simple inventory containing a count of different fruit types
        HashMap<String, Integer> fruitInventory = new HashMap<>();
        fruitInventory.put("apples", 30);
        fruitInventory.put("bananas", 15);
        fruitInventory.put("cherries", 45);

        // TODO: Calculate the average count of the inventory items
        int sum = 0;
        for (int values: fruitInventory.values()){
            sum += values;
        }
        int averageCount = sum/fruitInventory.size();
        
        
        // Finding how much each fruit type's count differs from the average
        for (Map.Entry<String, Integer> fruit : fruitInventory.entrySet()) {
            double differenceFromAverage = fruit.getValue() - averageCount;
            String statusMessage;
            // TODO: Check if the count is greater, less, or equal to the average and set the appropriate message
            if(differenceFromAverage > 0){
                statusMessage = "more";
            } else if (differenceFromAverage < 0) {
                statusMessage = "less";
            } else {
                statusMessage = "same";
            }
            System.out.println(fruit.getKey() + " has " + statusMessage);
        }
    }
}