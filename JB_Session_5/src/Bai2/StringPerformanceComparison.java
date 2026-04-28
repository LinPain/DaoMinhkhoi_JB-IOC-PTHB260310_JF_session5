package Bai2;

public class StringPerformanceComparison {
    public static void main(String[] args) {
        int iterations = 100000; // 100,000 lần (giảm bớt cho String để tránh chờ quá lâu)
        int largeIterations = 1000000; // 1,000,000 lần cho Builder/Buffer

        System.out.println("--- Bắt đầu so sánh hiệu suất ---");

        // 1. Kiểm tra với String
        long startTime = System.currentTimeMillis();
        String str = "Hello";
        for (int i = 0; i < iterations; i++) {
            str += " World";
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Thời gian nối String (" + iterations + " lần): " + (endTime - startTime) + " ms");

        // 2. Kiểm tra với StringBuffer
        startTime = System.currentTimeMillis();
        StringBuffer sBuffer = new StringBuffer("Hello");
        for (int i = 0; i < largeIterations; i++) {
            sBuffer.append(" World");
        }
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian nối StringBuffer (" + largeIterations + " lần): " + (endTime - startTime) + " ms");

        // 3. Kiểm tra với StringBuilder
        startTime = System.currentTimeMillis();
        StringBuilder sBuilder = new StringBuilder("Hello");
        for (int i = 0; i < largeIterations; i++) {
            sBuilder.append(" World");
        }
        endTime = System.currentTimeMillis();
        System.out.println("Thời gian nối StringBuilder (" + largeIterations + " lần): " + (endTime - startTime) + " ms");
    }
}