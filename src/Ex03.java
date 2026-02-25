import java.util.Scanner;

public class Ex03 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập chuỗi: ");
        String input1 = sc.nextLine();
        input1 = input1.trim().toLowerCase();
        Scanner sc2 = new Scanner(System.in);
        System.out.println("Nhập chuỗi: ");
        String input2 = sc2.nextLine();
        input2 = input2.toLowerCase();
        // kiểm tra input2 có phải là anagram của input1 không
        if (input1.length() != input2.length()) {
            System.out.println("Không phải anagram");
            return;
        }
        int[] count = new int[99];
        for (int i = 0; i < input1.length(); i++) {
            char c1 = input1.charAt(i);
            char c2 = input2.charAt(i);
            if (Character.isLetter(c1)) {
                count[c1 - 'a']++;
            }
            if (Character.isLetter(c2)) {
                count[c2 - 'a']--;
            }
        }
        for (int i = 0; i < 99; i++) {
            if (count[i] != 0) {
                System.out.println("Không phải anagram");
                return;
            }
        }
        System.out.println("Là anagram");


    }
}
