package dt;
import java.util.*;

public class DecisionTreeBuilder {

    public static class TreeNode {
        private String featureName;
        private Map<String, TreeNode> children;
        private String predictedClass;

        public TreeNode(String featureName) {
            this.featureName = featureName;
            this.children = new HashMap<>();
        }

        public TreeNode(String featureName, String predictedClass) {
            this.featureName = featureName;
            this.predictedClass = predictedClass;
        }

        public boolean isLeaf() {
            return predictedClass != null;
        }

        public void addChild(String featureValue, TreeNode child) {
            children.put(featureValue, child);
        }

        public String getFeatureName() {
            return featureName;
        }

        public Map<String, TreeNode> getChildren() {
            return children;
        }

        public String getPredictedClass() {
            return predictedClass;
        }
    }

    public TreeNode buildTree(List<Feature> features, List<String> targetValues) {
        if (features.isEmpty() || isPure(targetValues)) {
            return new TreeNode(null, majorityClass(targetValues));
        }

        DecisionTree decisionTree = new DecisionTree(features, targetValues);
        Feature bestFeature = decisionTree.getBestFeature();
        if (bestFeature == null) {
            return new TreeNode(null, majorityClass(targetValues));
        }
        TreeNode root = new TreeNode(bestFeature.getName());

        Map<String, List<Integer>> featureValueIndices = new HashMap<>();
        for (int i = 0; i < bestFeature.getValues().size(); i++) {
            String value = bestFeature.getValues().get(i).getValue();
            featureValueIndices.computeIfAbsent(value, k -> new ArrayList<>()).add(i);
        }

        for (Map.Entry<String, List<Integer>> entry : featureValueIndices.entrySet()) {
            String featureValue = entry.getKey();
            List<Integer> indices = entry.getValue();

            List<Feature> newFeatures = new ArrayList<>();
            for (Feature feature : features) {
                if (!feature.getName().equals(bestFeature.getName())) {
                    Feature subsetFeature = new Feature(feature.getName());
                    for (int index : indices) {
                        subsetFeature.addValue(feature.getValues().get(index));
                    }
                    newFeatures.add(subsetFeature);
                }
            }

            List<String> newTargetValues = new ArrayList<>();
            for (int index : indices) {
                newTargetValues.add(targetValues.get(index));
            }

            TreeNode child = buildTree(newFeatures, newTargetValues);
            root.addChild(featureValue, child);
        }

        return root;
    }


    private boolean isPure(List<String> targetValues) {
        Set<String> uniqueClasses = new HashSet<>(targetValues);
        return uniqueClasses.size() == 1;
    }

    private String majorityClass(List<String> targetValues) {
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String value : targetValues) {
            frequencyMap.put(value, frequencyMap.getOrDefault(value, 0) + 1);
        }

        return frequencyMap.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }
}

