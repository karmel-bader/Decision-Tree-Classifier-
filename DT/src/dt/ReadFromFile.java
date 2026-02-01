package dt;




import java.io.*;
import java.util.*;


public class ReadFromFile {


    static ArrayList<Feature> features = new ArrayList<>();

    public ReadFromFile() {

        try {
            Scanner scanner = new Scanner(new File("mushroom.csv"));

            String[] headers = scanner.nextLine().split(",");
            for (String header : headers) {
                String cleanHeader = header.trim().replace("-", " ").toUpperCase();
                Feature feature = new Feature(cleanHeader);
                features.add(feature);
            }
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue; 

                String[] values = line.split(",");
                if (values.length != headers.length) {
                    continue;
                }
                for (int i = 0; i < values.length; i++) {
                    Feature feature = features.get(i);
                    Value value = new Value(values[i]);
                    feature.addValue(value); // add to values array list

                }
            }
            scanner.close();
        } catch (Exception exception) {
            exception.printStackTrace();
        }






    }


}
