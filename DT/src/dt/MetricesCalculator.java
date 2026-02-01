
package dt;
import java.util.List;
public class MetricesCalculator {
    public static void calculateMetrics(List<String> actual, List<String> predicted) {
        int tp = 0, fp = 0, tn = 0, fn = 0;

        for (int i = 0; i < actual.size(); i++) {
            String actualLabel = actual.get(i);
            String predictedLabel = predicted.get(i);

            if (actualLabel.equals("EDIBLE")) {
                if (predictedLabel.equals("EDIBLE")) tp++;
                else fn++;
            } else if (actualLabel.equals("POISONOUS")) {
                if (predictedLabel.equals("POISONOUS")) tn++;
                else fp++;
            }
        }

        double accuracy = (tp + tn) / (double) Math.max(1, (tp + tn + fp + fn));
        double precision = tp / (double) Math.max(1, (tp + fp));
        double recall = tp / (double) Math.max(1, (tp + fn));
        double f1Score = 2 * ((precision * recall) / Math.max(1, (precision + recall)));

        System.out.println("Accuracy: " + accuracy);
        System.out.println("Precision: " + precision);
        System.out.println("Recall: " + recall);
        System.out.println("F1-Score: " + f1Score);
    }
}

