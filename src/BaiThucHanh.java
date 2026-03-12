import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class BaiThucHanh {
    public static class Product {
        private int id;
        private String name;
        private double price;
        private int quantity;
        private String category;

        public Product(int id, String name, double price, int quantity, String category) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
            this.category = category;
        }

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }

        public void printTableRow() {
            System.out.printf("| %-5d | %-20s | %-10f | %-8d | %-15s |\n",
                    id, name, price, quantity, category);
        }
    }

    static class InvalidProductException extends Exception {
        public InvalidProductException(String message) {
            super(message);
        }
    }

    static class ProductManager {
        List<Product> productList = new ArrayList<>();

        public void addProduct(Product product) throws InvalidProductException {
            boolean isDuplicate = productList.stream().anyMatch(p -> p.getId() == product.getId());
            if (isDuplicate) {
                throw new InvalidProductException("Lỗi ID đã tồn tại trong kho!");
            }
            productList.add(product);
            System.out.println(" Đã thêm sản phẩm thành công!");
        }

        public void displayProducts() {
            if (productList.isEmpty()) {
                System.out.println(" Kho hàng hiện đang trống.");
                return;
            }

            System.out.printf("| %-5s | %-20s | %-10s | %-8s | %-15s |\n",
                    "ID", "Tên sản phẩm", "Giá", "Số lượng", "Danh mục");

            productList.forEach(Product::printTableRow);
        }

        public void updateQuantity(int id, int newQuantity) throws InvalidProductException {
            Optional<Product> optionalProduct = productList.stream().filter(p -> p.getId() == id).findFirst();

            Product product = optionalProduct.orElseThrow(() ->
                    new InvalidProductException("Lỗi Không tìm thấy sản phẩm với ID " + id + " để cập nhật!")
            );

            product.setQuantity(newQuantity);
            System.out.println(" Đã cập nhật số lượng thành công!");
        }

        public void removeOutOfStock() {
            boolean isRemoved = productList.removeIf(p -> p.getQuantity() == 0);
            if (isRemoved) {
                System.out.println(" Đã dọn dẹp các sản phẩm hết hàng.");
            } else {
                System.out.println(" Không có sản phẩm nào hết hàng cần xóa.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductManager manager = new ProductManager();
        int choice = 0;

        do {
            // ĐÃ SỬA: Xóa các ký tự \n ở cuối System.out.println để menu không bị giãn dòng quá mức
            System.out.println("\n========= PRODUCT MANAGEMENT SYSTEM =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("5. Thoát chương trình");
            System.out.println("=============================================");
            System.out.print("Nhập lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("-> Vui lòng nhập số hợp lệ!");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Nhập ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập tên sản phẩm: ");
                        String name = sc.nextLine();
                        System.out.print("Nhập giá: ");
                        double price = Double.parseDouble(sc.nextLine());
                        System.out.print("Nhập số lượng: ");
                        int qty = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập danh mục: ");
                        String category = sc.nextLine();

                        Product newProduct = new Product(id, name, price, qty, category);
                        manager.addProduct(newProduct);
                    } catch (InvalidProductException e) {
                        System.err.println(e.getMessage());
                    } catch (Exception e) {
                        System.err.println(" Lỗi định dạng nhập liệu");
                    }
                    break;
                case 2:
                    manager.displayProducts();
                    break;
                case 3:
                    try {
                        System.out.print("Nhập ID sản phẩm cần cập nhật: ");
                        int updateId = Integer.parseInt(sc.nextLine());
                        System.out.print("Nhập số lượng mới: ");
                        int newQty = Integer.parseInt(sc.nextLine());

                        manager.updateQuantity(updateId, newQty);
                    } catch (InvalidProductException e) {
                        System.err.println(e.getMessage());
                    } catch (Exception e) {
                        System.err.println("-> Lỗi định dạng nhập liệu! Vui lòng thử lại.");
                    }
                    break;
                case 4:
                    manager.removeOutOfStock();
                    break;
                case 5:
                    System.out.println(" Đã thoát chương trình");
                    break;
                default:
                    System.out.println(" Lựa chọn không hợp lệ");
            }
        } while (choice != 5);

        sc.close();
    }
}