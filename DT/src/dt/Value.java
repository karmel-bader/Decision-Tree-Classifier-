package dt;


public class Value {
    private String value;
    private int frequency;

    public Value(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
    public int getFrequency() {
        return frequency;
    }
    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }

    @Override
    public String toString() {
        return value;
    }

}
