package com.company;

public class t202410101001 {
    public static void main(String[] args) {
        String input = "Thisisaverylongstringthatwearegoingtosplitbyfourcharacters.";
        String result = splitAndPadString(input, 4);
        System.out.println(result);
    }

    public static String splitAndPadString(String input, int blockSize) {
        StringBuilder sb = new StringBuilder();
        int length = input.length();
        int numFullBlocks = length / blockSize;

        for (int i = 0; i < numFullBlocks; i++) {
            sb.append(input.substring(i * blockSize, (i + 1) * blockSize));
            if (i < numFullBlocks - 1) {
                sb.append(" ");
            }
        }

        String lastBlock = input.substring(numFullBlocks * blockSize);
        if (lastBlock.length() < blockSize) {
            lastBlock = padStringWithAsterisks(lastBlock, blockSize);
        }
        sb.append(lastBlock);

        return sb.toString();
    }

    private static String padStringWithAsterisks(String str, int totalLength) {
        StringBuilder sb = new StringBuilder(str);
        int padLength = totalLength - str.length();
        for (int i = 0; i < padLength; i++) {
            sb.append('*');
        }
        return sb.toString();
    }
}