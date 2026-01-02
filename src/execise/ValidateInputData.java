package execise;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class ValidateInputData {
    public static void main(String[] args) {
        /*
         * Nhập thông tin của sinh viên gồm:
         *  - Tuổi: số nguyên có giá trị lớn hơn hoặc bằng 18
         *  - Điểm trung bình: số float, có giá trị trong khoảng 0-10
         *  - Ngày sinh: date, có định dạng là dd/MM/yyyy
         * */
        Scanner scanner = new Scanner(System.in);
        int age = inputAge(scanner);
        float avgMark = inputAvgMark(scanner);
        Date birthDate = inputBirthDate(scanner);

    }

    public static int inputAge(Scanner scanner) {
        System.out.println("Nhập vào tuổi của sinh viên:");
        do {
            try {
                int age = Integer.parseInt(scanner.nextLine());
                if (age >= 18) {
                    return age;
                }
                System.err.println("Tuổi phải lớn hơn hoặc bằng 18, vui lòng nhập lại");
            } catch (Exception e) {
                System.err.println("Tuổi phải là số nguyên, vui lòng nhập lại");
            }
        } while (true);
    }

    public static float inputAvgMark(Scanner scanner) {
        System.out.println("Nhập vào điểm trung bình của sinh viên:");
        do {
            try {
                float avgMark = Float.parseFloat(scanner.nextLine());
                if (avgMark >= 0 && avgMark <= 10) {
                    return avgMark;
                }
                System.err.println("Điểm trung bình trong khoảng 0-10, vui lòng nhập lại");
            } catch (Exception e) {
                System.err.println("Điểm trung bình phải là số thực, vui lòng nhập lại");
            }
        } while (true);
    }

    public static Date inputBirthDate(Scanner scanner) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Nhập vào ngày sinh của sinh viên:");
        do {
            try {
                Date birthDate = sdf.parse(scanner.nextLine());
                return birthDate;
            } catch (ParseException e) {
                System.err.println("Ngày sinh có định dạng là dd/MM/yyyy, vui lòng nhập lại");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } while (true);
    }
}
