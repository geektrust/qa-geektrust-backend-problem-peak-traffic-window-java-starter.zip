public class Main {

    /* Implement your solution inside this method.
       The return value should be a string in the format "<maximum_count> <end_timestamp_of_earliest_peak_window>". */
    public String handle(int n, long w, long[] timestamps) {
        // WRITE YOUR CODE HERE.
        return null;
    }

    /*
     ***********************************************
     * This is the driver code. Don't change it!!!
     * *********************************************
     */
    public static void main(String[] args) {
        /*
         * Format of the 'args' array:
         * [
         *  "<N> <W>",
         *  "<timestamp 1> <timestamp 2> ... <timestamp N>"
         * ]
         *
         * The code evaluator will execute this code by using the command
         * java -jar dist/lib/dist.jar '8 5' '1 2 3 7 8 9 10 11'
         */
        String[] header = args[0].trim().split("\\s+");
        int n = Integer.parseInt(header[0]);
        long w = Long.parseLong(header[1]);

        String[] tokens = args[1].trim().split("\\s+");
        long[] timestamps = new long[n];
        for (int i = 0; i < n; i++) {
            timestamps[i] = Long.parseLong(tokens[i]);
        }

        String output = new Main().handle(n, w, timestamps);
        System.out.println(output);
    }
}
