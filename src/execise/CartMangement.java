package execise;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CartMangement {
    public static List<Product> listProducts = new ArrayList<Product>();

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        Product product1 = new Product("P01", "Bim bim", 15);
        Product product2 = new Product("P02", "Coca cola", 10);
        Product product3 = new Product("P03", "Bò húc", 12);
        listProducts.add(product1);
        listProducts.add(product2);
        listProducts.add(product3);
        ShoppingCart shoppingCart = new ShoppingCart();
        do {
            System.out.println("***********MENU************");
            System.out.println("1. Xem danh sách sản phẩm");
            System.out.println("2. Thêm sản phẩm vào giỏ hàng");
            System.out.println("3. Xóa sản phẩm khỏi giỏ hàng");
            System.out.println("4. Xem giỏ hàng");
            System.out.println("5. Thanh toán");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    CartMangement.displayListProduct();
                    break;
                case 2:
                    CartMangement.addProductToCart(scanner, shoppingCart);
                    break;
                case 3:
                    CartMangement.removeProductFromCart(scanner, shoppingCart);
                    break;
                case 4:
                    CartMangement.displayShoppingCart(shoppingCart);
                    break;
                case 5:
                    CartMangement.paymentShoppingCart(shoppingCart);
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng chọn từ 1-6");
            }
        } while (true);
    }

    public static void displayListProduct() {
        for (Product product : listProducts) {
            System.out.println(product);
        }
    }

    public static void addProductToCart(Scanner scanner, ShoppingCart shoppingCart) {
        System.out.println("Chọn sản phẩm cần thêm:");
        for (int i = 0; i < listProducts.size(); i++) {
            System.out.printf("%d. %s\n", i, listProducts.get(i).getName());
        }
        System.out.printf("Chọn sản phẩm:");
        int indexProduct = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào số lượng cần mua:");
        int quantity;
        do {
            try {
                quantity = Integer.parseInt(scanner.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.err.println("Lỗi: số lượng không hợp lệ, vui lòng nhập lại");
            }
        } while (true);
        shoppingCart.addCartItem(listProducts.get(indexProduct), quantity);
    }

    public static void removeProductFromCart(Scanner scanner, ShoppingCart shoppingCart) throws Exception {
        System.out.println("Nhập vào mã sản phẩm cần xóa:");
        String productId = scanner.nextLine();
        shoppingCart.removeCartItem(productId);
    }

    public static void displayShoppingCart(ShoppingCart shoppingCart) {
        shoppingCart.displayCart();
    }

    public static void paymentShoppingCart(ShoppingCart shoppingCart) {
        shoppingCart.checkout();
    }
}
