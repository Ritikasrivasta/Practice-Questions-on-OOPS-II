public class DataSet {

    private double[] data;
    private int dataSize;
    private double sum;

    public DataSet() {
        data = new double[100];
        dataSize = 0;
        sum = 0;
    }

    public void add(double value) {
        data[dataSize] = value;
        dataSize++;
        sum += value;
    }

    public double getAverage() {
        if (dataSize == 0) {
            return 0;
        } else {
            return sum / dataSize;
        }
    }

    public double getStandardDeviation() {
        double mean = getAverage();
        double sumOfSquares = 0;

        for (int i = 0; i < dataSize; i++) {
            sumOfSquares += Math.pow(data[i] - mean, 2);
        }

        return Math.sqrt(sumOfSquares / dataSize);
    }

    public static double calculateAverage(DataSet[] sets) {
        double total = 0;

        for (int i = 0; i < sets.length; i++) {
            total += sets[i].getAverage();
        }

        return total / sets.length;
    }

    public static void main(String[] args) {


        DataSet d1 = new DataSet();
        d1.add(10);
        d1.add(20);
        d1.add(30);

   
        DataSet d2 = new DataSet();
        d2.add(40);
        d2.add(50);
        d2.add(60);

        System.out.println("Average of DataSet 1: " + d1.getAverage());
        System.out.println("Standard Deviation of DataSet 1: " + d1.getStandardDeviation());

        System.out.println("Average of DataSet 2: " + d2.getAverage());
        System.out.println("Standard Deviation of DataSet 2: " + d2.getStandardDeviation());

        DataSet[] sets = { d1, d2 };

        System.out.println("Average of all DataSet averages: " +
                DataSet.calculateAverage(sets));
    }
}
