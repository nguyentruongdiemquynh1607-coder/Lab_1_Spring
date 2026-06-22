import java.util.List;

public class Main {

    // sử dụng record định nghĩa nhanh cấu trúc dữ liệu
    public record Product(String name, double price, String category) {}

    public static void main(String[] args) {

        // xóa bỏ khoảng trắng thừa ở đầu các chuỗi "Electronics" và "Accessories"
        var products = List.of(
                new Product("SamSung Galaxy S25 Ultra", 23000.0, "Electronics"),
                new Product("MacBook Pro", 2000.0, "Electronics"),
                new Product("Bàn phím cơ", 150.0, "Accessories"),
                new Product("Chuột không dây", 80.0, "Accessories"),
                new Product("Tivi Sony 4K", 1200.0, "Electronics")
        );

        System.out.println("--- Danh sách sản phẩm ---");
        products.forEach(System.out::println);

        // var giảm bớt các dòng khai báo dài
        var filteredProducts = products.stream()
                // Nhờ Record, các code trong hàm .filter của Stream rất gọn gàng
                .filter(p -> p.category().equals("Electronics"))
                .filter(p -> p.price() > 1000.0)
                .toList(); //

        System.out.println("\n--- Kết quả sau khi lọc (Electronics > 1000$) ---");
        filteredProducts.forEach(System.out::println);
    }
}