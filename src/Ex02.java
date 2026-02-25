import java.util.Scanner;

public class Ex02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số phần tử cho mảng: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Số phần tử không hợp lệ.");
            sc.close();
            return;
        }

        int[] arr1 = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            arr1[i] = sc.nextInt();
        }

        System.out.println("\nMảng ban đầu:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr1[i] + " ");
        }
        int[] arr2 = new int[n];
        int newSize = 0;
        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;
            for (int j = 0; j < newSize; j++) {
                if (arr1[i] == arr2[j]) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                arr2[newSize] = arr1[i];
                newSize++;
            }
        }

        System.out.println("\nMảng sau khi xóa phần tử trùng nhau:");
        for (int i = 0; i < newSize; i++) {
            System.out.print(arr2[i] + " ");
        }
        System.out.println();
        //  ==== PHẦN 2 =====
        Scanner sc2 = new Scanner(System.in);
        System.out.print("Nhập số phần tử cho mảng: ");
        int k = sc2.nextInt();
        if (k <= 0) {
            System.out.println("Số phần tử không hợp lệ.");
            sc.close();
            return;
        }

        int[] arr3 = new int[n];
        for (int i = 0; i < k; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            arr3[i] = sc.nextInt();
        }

        System.out.println("\nMảng ban đầu:");
        for (int i = 0; i < k; i++) {
            System.out.print(arr3[i] + " ");
        }
        // tìm đoạn tăng dài liên tiếp , hiện thị các phần tử của đoạn tăng dài nhất và index của từng phần tử đó
        int maxLength = 1;
        int startIndex = 0;
        int currentLength = 1;
        for (int i = 0; i < n; i++) {
            if (i > 0 && arr3[i] - arr3[i - 1] == 1) {
                currentLength++;
            } else {
                if (currentLength > maxLength) {
                    maxLength = currentLength;
                    startIndex = i - currentLength;
                }
                currentLength = 1;
            }
        }
        // kiểm tra đoạn tăng cuối cùng
        if (currentLength > maxLength) {
            maxLength = currentLength;
            startIndex = n - currentLength;
        }
        System.out.println("\nĐộ dài đoạn tăng dài nhất: " + maxLength);
        System.out.println("\nĐoạn tăng dài nhất:");
        for (int i = startIndex; i < startIndex + maxLength; i++) {
            System.out.print(arr3[i] + " (index: " + i + ") ");
        }
    }
}
