package com.odev;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        File oldLog = new File("pca_aop_execution.log");
        if (oldLog.exists()) {
            oldLog.delete();
        }

        IrisPCAProcessor processor = new IrisPCAProcessor();

        try {
            double[][] rawData = processor.loadAndInspectDataset("iris.csv");
            double[][] standardizedData = processor.preprocessData(rawData);
            double[][] pcaResult = processor.applyPCA(standardizedData, 2);
            processor.visualizeResults(pcaResult, "iris_pca_sonuc.png");

            System.out.println("\n--- AOP HATA YAKALAMA TESTİ BAŞLATILIYOR ---");
            try {
                double[][] corruptedData = {{5.1, Double.NaN, 1.4, 0.2}};
                processor.preprocessData(corruptedData);
            } catch (IllegalArgumentException e) {
                System.out.println("Test Basarili: Bozuk veri AOP katmani tarafindan engellendi ve loglandi.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            PerformanceMetric.printSummaryTable();
        }
    }
}
