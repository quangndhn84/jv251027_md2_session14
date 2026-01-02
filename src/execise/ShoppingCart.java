package execise;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<CartItem> listCartItems = new ArrayList<>();

    public List<CartItem> getListCartItems() {
        return listCartItems;
    }

    public void setListCartItems(List<CartItem> listCartItems) {
        this.listCartItems = listCartItems;
    }

    public void addCartItem(Product product, int quantity) {
        if (getListCartItems().isEmpty()) {
            //Giỏ hàng chưa có sản phẩm --> add cartItem
            CartItem cartItem = new CartItem(product, quantity);
            listCartItems.add(cartItem);
        } else {
            //Kiểm tra sản phẩm cần mua có trong giỏ hàng chưa
            boolean isExist = false;
            for (CartItem cartItem : listCartItems) {
                if (cartItem.getProduct().getId().equals(product.getId())) {
                    //Sản phẩm đã tồn tại trong giỏ hàng
                    isExist = true;
                    //Tăng số lượng
                    cartItem.setQuantity(cartItem.getQuantity() + quantity);
                    break;
                }
            }
            if (!isExist) {
                //Chưa tồn tại --> add vào listCartItems
                CartItem cartItem = new CartItem(product, quantity);
                listCartItems.add(cartItem);
            }
        }
    }

    public void removeCartItem(String productId) throws Exception {
        if (listCartItems.isEmpty()) {
            System.err.println("Giỏ hàng chưa có sản phẩm");
            return;
        }
        //foreach: làm việc trực tiếp trên cartItem --> không xóa được cartItem khi đang đứng tại đó
        for (int i = 0; i < listCartItems.size(); i++) {
            if (listCartItems.get(i).getProduct().getId().equals(productId)) {
                //Mã sản phẩm tồn tại trong giỏ hàng --> xóa
                listCartItems.remove(i);
                return;
            }
        }
        throw new Exception("Lỗi: Không tìm thấy sản phẩm trong giỏ hàng");
    }

    public void displayCart() {
        for (CartItem cartItem : listCartItems) {
            System.out.printf("Sản phẩm: %s - Số lượng: %d\n", cartItem.getProduct(), cartItem.getQuantity());
        }
    }

    public void checkout() {
        double totalAmount = 0;
        for (CartItem cartItem : listCartItems) {
            totalAmount += cartItem.getAmount();
        }
        System.out.println("Giỏ hàng đã được thanh toán với số tiền là: " + totalAmount);
    }

}
