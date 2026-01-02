package exception;

import java.io.File;
import java.io.FileInputStream;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        //Checked Exception - Phát hiện trong thời gian compile code
//        File file = new File("D://abc/abc");
//        FileInputStream fis = new FileInputStream(file);
        Scanner scanner = new Scanner(System.in);
        System.out.println("***********BẮT ĐẦU CHƯƠNG TRÌNH***************");
        /* XỬ LÝ EXCEPTION
         * try: dùng bắt các exception xảy ra trong khối lệnh
         * catch: xử lý các exception
         * finally: Xử lý khi có lỗi hay không có lỗi
         * */
        try {
            System.out.println("Nhập vào số thứ nhất:");
            //Unchecked Exception - Phát hiện trong thời gian runtime
            //NumberFormatException: Không convert được sang kiểu int
            int firstNumber = Integer.parseInt(scanner.nextLine());
            System.out.println("Nhập vào số thứ hai:");
            //NumberFormatException: Không convert được sang kiểu int
            int secondNumber = Integer.parseInt(scanner.nextLine());
            //Arthimathic Exception: Chia 0
            int div = firstNumber / secondNumber;
            System.out.println("Thương 2 số là: " + div);
        } catch (NumberFormatException e) {
            //In nội dung lỗi
//            e.printStackTrace();
            e.fillInStackTrace();
            System.out.println("Xử lý lỗi number format exception");
        } catch (ArithmeticException e) {
            e.fillInStackTrace();
            System.out.println("Xử lý lỗi Arithmetic Exception");
        } catch (Exception e) {
            e.fillInStackTrace();
            System.out.println("Xử lý các lỗi ngoại lệ khác");
        } finally {
            System.out.println("***********KẾT THÚC CHƯƠNG TRÌNH***************");
        }

    }
}
