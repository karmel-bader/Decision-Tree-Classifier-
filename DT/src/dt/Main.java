
package dt;
import java.util.*;

public class Main {

	static Feature targetFeature = null;
	public static void main(String[] args) {

		ReadFromFile read = new ReadFromFile();
		List<Feature> features = read.features;
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter Target Class Name: ");
		String targetName = scan.next();
		for (int i = 0; i < features.size(); i++) {
			if (targetName.toLowerCase().equals(features.get(i).getName().toLowerCase())) {
				targetFeature = features.remove(i);
				break;
			}
		}
		if(targetFeature == null) {
			System.out.print("The Target Class Dose Not Exist");
		}
		List<String> targetValues = new ArrayList<>();
		for (Value value : targetFeature.getValues()) {
			targetValues.add(value.getValue());
		}
		List<List<Integer>> splitIndices = DataSplitter.splitData(targetValues.size(), 0.7);
		List<Integer> trainingIndices = splitIndices.get(0);
		List<Integer> testingIndices = splitIndices.get(1);

		List<Feature> splittedFeatures = new ArrayList<>();
		List<String> targetSplitted = new ArrayList<>();
		for(Feature feature : features) {
			List<Value> f = feature.getValues();
			Feature ff = new Feature(feature.getName(), new ArrayList<>());
			for(int index : trainingIndices) {
				ff.getValues().add(f.get(index));
			}
			splittedFeatures.add(ff);
		}
		for(int index : trainingIndices) {
			targetSplitted.add(targetValues.get(index));
		}

		DecisionTreeBuilder builder = new DecisionTreeBuilder();
		DecisionTreeBuilder.TreeNode root = builder.buildTree(splittedFeatures, targetSplitted);

		List<String> predictions = new ArrayList<>();
		for (int index : testingIndices) {
			String predicted = predict(root, index, features);
			predictions.add(predicted);
		}

		List<String> actual = new ArrayList<>();
		for (int index : testingIndices) {
			actual.add(targetValues.get(index));
		}

		MetricesCalculator.calculateMetrics(actual, predictions);

		printTree(root, "");
	}

	private static void printTree(DecisionTreeBuilder.TreeNode node, String indent) {
		if (node.isLeaf()) {
			System.out.println(indent + "Predict: " + node.getPredictedClass());
		} else {
			System.out.println(indent + "Feature: " + node.getFeatureName());
			for (String value : node.getChildren().keySet()) {
				System.out.println(indent + "  Value: " + value);
				printTree(node.getChildren().get(value), indent + "    ");
			}
		}
	}

	private static String predict(DecisionTreeBuilder.TreeNode node, int index, List<Feature> features) {
		if (node.isLeaf()) {
			return node.getPredictedClass();
		} else {
			for (String value : node.getChildren().keySet()) {
				if (value.equals(features.get(getFeatureIndex(features, node.getFeatureName())).getValues().get(index)
						.getValue())) {
					return predict(node.getChildren().get(value), index, features);
				}
			}
			List<String> list = new ArrayList<>(targetFeature.getUniqueValues());
			int randomIndex = (new Random()).nextInt(list.size());
			return list.get(randomIndex);
		}

	}

	private static int getFeatureIndex(List<Feature> features, String featureName) {
		for (int i = 0; i < features.size(); i++) {
			if (featureName.equals(features.get(i).getName())) {
				return i;
			}
		}
		return -1;
	}
}
