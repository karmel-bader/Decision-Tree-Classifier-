package dt;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DataSplitter {


    public static List<List<Integer>> splitData(int dataSize, double trainingRatio) {

        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < dataSize; i++) { // all indices of the file
            indices.add(i);
        }


        Collections.shuffle(indices);

        int trainSize = (int) (dataSize * trainingRatio);
        List<Integer> trainingIndices = indices.subList(0, trainSize);
        List<Integer> testingIndices = indices.subList(trainSize, indices.size());

        List<List<Integer>> splitData = new ArrayList<>();
        splitData.add(trainingIndices);
        splitData.add(testingIndices);
        return splitData;
    }
}



