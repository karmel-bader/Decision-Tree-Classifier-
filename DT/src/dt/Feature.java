package dt;
import java.util.ArrayList;
import java.util.List;


public class Feature {
    private String name;
    private List<Value> values;


    public Feature(String name) {
        this.name = name;
        this.values = new ArrayList<>();
    }

    public Feature(String name, List<Value> values) {
        this.name = name;
        this.values = new ArrayList<>(values);
    }

    public String getName() {
        return name;
    }

    public List<Value> getValues() {
        return values;
    }

    public void addValue(Value value) {
        this.values.add(value);
    }

    public List<String> getUniqueValues() {
        List<String> uniqueValues = new ArrayList<>();
        for (Value value : values) {
            if (!uniqueValues.contains(value.getValue())) {
                uniqueValues.add(value.getValue());
            }
        }
        return uniqueValues;
    }

    // to calculate the frequency of the target values
    public void calculateFreq(String value) {
        int freq = 0;
        for (Value v : values) {
            if (v.getValue().equals(value)) {
                freq++;
            }
        }
        for (Value v : values) {
            if (v.getValue().equals(value)) {
                v.setFrequency(freq);
            }
        }
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Feature: ").append(name).append("\n");
        sb.append("Values: ");
        for (Value value : values) {
            sb.append(value.getValue()).append(", ");
        }
        return sb.toString();
    }

    public void setValues(List<Value> values) {
        this.values = values;
    }


}

