import java.util.Scanner;

public class Ex01 {
    // phần 1
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi: ");
        String input1 = sc.nextLine();
        input1 = input1.trim();
        String[] words = input1.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)));
            }
            if (word.length() > 1) {
                result.append(word.substring(1).toLowerCase());
            }
        }
        System.out.println("Chuỗi sau khi xử lý: " + result.toString());


        Scanner sc2 = new Scanner(System.in);
        System.out.print("\nNhập chuỗi: ");
        String input2 = sc2.nextLine();
        input2 = input2.trim();
        for(int i = 0; i < input2.length(); i++) {
            char c = input2.charAt(i);
            if (c == '@') {
                // kiểm tra có đúng 1 dấu @
                if (input2.indexOf('@') != input2.lastIndexOf('@')) {
                    System.out.println("Email không hợp lệ: có nhiều hơn 1 dấu @");
                    return;
                }
                if (input2.indexOf('.', input2.indexOf('@')) == -1) {
                    System.out.println("Email không hợp lệ: không có dấu chấm sau @");
                    return;
                }
            } else if (Character.isWhitespace(c)) {
                System.out.println("Email không hợp lệ: có khoảng trắng");
                return;
            } else {
                System.out.println("Email hợp lệ");
                break;
            }
        }
        }
    }



