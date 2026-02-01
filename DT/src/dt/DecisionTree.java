package dt;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DecisionTree {

    private List<Feature> features;
    private List<String> targetValues;

    public DecisionTree(List<Feature> features, List<String> targetValues) {
        this.features = features;
        this.targetValues = targetValues;
    }

    // Calculate entropy of the target attribute
    public double calculateEntropy() {
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String target : targetValues) {
            frequencyMap.put(target, frequencyMap.getOrDefault(target, 0) + 1);
        }

        double entropy = 0.0;
        int total = targetValues.size();

        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            double p = (double) entry.getValue() / total;
            entropy += -1 * p * (Math.log(p) / Math.log(2)); // log base 2
        }

        return entropy;
    }

    // Calculate information gain for a specific feature
    public double calculateGainRatio(Feature feature) {
        double totalEntropy = calculateEntropy(); // entropy for target
        double weightedEntropy = 0.0;

        Map<String, List<Integer>> valueIndexesMap = new HashMap<>();

        // Group target indices by feature values
        for (int i = 0; i < feature.getValues().size(); i++) {
            String featureValue = feature.getValues().get(i).getValue(); 
            valueIndexesMap.computeIfAbsent(featureValue, k -> new ArrayList<>()).add(i); 
        }

        int total = targetValues.size();

        for (Map.Entry<String, List<Integer>> entry : valueIndexesMap.entrySet()) {
            String featureValue = entry.getKey();
            List<Integer> indices = entry.getValue();

            // Calculate the entropy of the subset
            Map<String, Integer> subsetFrequencyMap = new HashMap<>();
            for (int index : indices) {
                String targetValue = targetValues.get(index);
                subsetFrequencyMap.put(targetValue, subsetFrequencyMap.getOrDefault(targetValue, 0) + 1);
            }

            double subsetEntropy = 0.0;
            for (Map.Entry<String, Integer> subsetEntry : subsetFrequencyMap.entrySet()) {
                double p = (double) subsetEntry.getValue() / indices.size();
                subsetEntropy += -1 * p * (Math.log(p) / Math.log(2));
            }

            weightedEntropy += ((double) indices.size() / total) * subsetEntropy;
        }

        return (totalEntropy - weightedEntropy); 
    }
    
    
    public double calculateSplitInformation(Feature feature) {
        int total = targetValues.size();
        Map<String, Integer> valueCounts = new HashMap<>();

        // Count occurrences of each feature value
        for (int i = 0; i < feature.getValues().size(); i++) {
            String featureValue = feature.getValues().get(i).getValue();
            valueCounts.put(featureValue, valueCounts.getOrDefault(featureValue, 0) + 1);
        }

        // Calculate split information
        double splitInfo = 0.0;
        for (int count : valueCounts.values()) {
            double probability = (double) count / total;
            if (probability > 0) { // Avoid log(0)
                splitInfo += -1 * probability * (Math.log(probability) / Math.log(2));
            }
        }

        return splitInfo == 0 ? 1e-5 : splitInfo; // Avoid division by zero in Gain Ratio
    }

    
  

    // Get the best feature to split based on information gain
    public Feature getBestFeature() {
        Feature bestFeature = null;
        double maxGain = Double.MIN_VALUE;

        for (Feature feature : features) {
            double gain = calculateGainRatio(feature);
            if (gain > maxGain) {
                maxGain = gain;
                bestFeature = feature;
            }
        }
        return bestFeature;
    }
}



