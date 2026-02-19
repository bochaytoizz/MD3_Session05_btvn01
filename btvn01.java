package session05;

import java.util.Scanner;

public class btvn01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập chuỗi văn bản
        System.out.println("Nhập chuỗi văn bản:");
        String text = scanner.nextLine();

        // Nhập từ cần tìm
        System.out.println("Nhập từ cần tìm:");
        String word = scanner.nextLine();

        // Tìm vị trí xuất hiện đầu tiên
        int position = text.indexOf(word);

        // Kiểm tra kết quả
        if (position != -1) {
            System.out.println("Từ cần tìm xuất hiện tại vị trí: " + position);
        } else {
            System.out.println("Từ cần tìm không xuất hiện trong chuỗi!");
        }

        scanner.close();
    }
}
