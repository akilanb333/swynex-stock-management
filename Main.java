
import service.CsvStockProcessor;

public class Main {

    public static void main(String[] args) {

        String inputFile = "data/practice-data.csv";
        String outputFile = "data/stock-output.csv";

        if (args.length >= 2) {
            inputFile = args[0];
            outputFile = args[1];
        }

        try {

            System.out.println("STOCK MANAGEMENT SYSTEM");
            System.out.println("-----------------------");

            int count = CsvStockProcessor.process(
                inputFile,
                outputFile
            );

            System.out.println(
                "Records processed: " + count
            );

            System.out.println(
                "Output saved: " + outputFile
            );

            System.out.println("Processing completed!");

        } catch (Exception e) {

            System.out.println(
                "Processing failed: " + e.getMessage()
            );
        }
    }
}
