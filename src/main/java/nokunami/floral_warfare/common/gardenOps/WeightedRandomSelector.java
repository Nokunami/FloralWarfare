package nokunami.floral_warfare.common.gardenOps;

import net.minecraft.util.RandomSource;

import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.concurrent.ThreadLocalRandom;

public class WeightedRandomSelector<T> {
    private NavigableMap<Double, T> map = new TreeMap<>();
    private double totalWeight = 0;

    public void add(T item, double weight) {
        if (weight <= 0) return;
//        totalWeight += weight;
        double invertedWeight = 1.0 / weight;
        totalWeight += invertedWeight;
        map.put(totalWeight, item);
    }

    public T next() {
        if (map.isEmpty()) return null;
        // Generate a random cursor between 0.0 (inclusive) and totalWeight (exclusive)
//        double value = ThreadLocalRandom.current().nextDouble() * totalWeight;
        double value = Math.random() * totalWeight;
        // Find the lowest entry strictly greater than the cursor
        return map.higherEntry(value).getValue();
    }

    public T next(RandomSource random) {
        if (map.isEmpty()) return null;
        double value = random.nextDouble() * totalWeight;
        return map.higherEntry(value).getValue();
    }

    public static void main(String[] args) {
        WeightedRandomSelector<String> lootBox = new WeightedRandomSelector<>();
        lootBox.add("Common Item", 70.0);
        lootBox.add("Rare Item", 25.0);
        lootBox.add("Legendary Item", 5.0);

        // Test selection
        for (int i = 0; i < 5; i++) {
            System.out.println("Dropped: " + lootBox.next());
        }
    }
}
