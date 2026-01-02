package exception;

import java.util.Scanner;

public class Throw_Throws_Demo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào số thứ nhất:");
        //Unchecked Exception - Phát hiện trong thời gian runtime
        //NumberFormatException: Không convert được sang kiểu int
        int firstNumber = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào số thứ hai:");
        //NumberFormatException: Không convert được sang kiểu int
        int secondNumber = Integer.parseInt(scanner.nextLine());
        int div = divTwoNumber(firstNumber, secondNumber);
        System.out.println("Thương 2 số là: " + div);
    }

    public static int divTwoNumber(int firstNumber, int secondNumber) throws ArithmeticException {
        //throw xử lý exception (ném ngoại lệ) cho trường hợp cụ thể
//        if (secondNumber == 0) {
//            throw new ArithmeticException("Lỗi chia cho 0");
//        }
        int div = firstNumber / secondNumber;
        return div;
    }
}
