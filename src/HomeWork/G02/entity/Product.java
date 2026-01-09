package HomeWork.G02.entity;

import java.math.BigDecimal;
import java.util.Scanner;

public class Product {
//    product_id    serial primary key,
//    product_name  varchar(255)   not null,
//    product_price DECIMAL(10, 2) NOT NULL
    private int productId;
    private String productName;
    private BigDecimal productPrice;

    public Product() {
    }

    public Product(int productId, String productName, BigDecimal productPrice) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(BigDecimal productPrice) {
        this.productPrice = productPrice;
    }

    public void inputData(Scanner scanner) {
        productNameInput(scanner);
        productPriceInput(scanner);
    }

    public void productNameInput(Scanner scanner) {
        System.out.println("Enter product name: ");
        do {
            try{
                String productName = scanner.nextLine().trim();
                if (productName.isEmpty()){
                    throw new Exception("Product name is empty");
                }else{
                    this.productName = productName;
                    break;
                }
            }catch(Exception e){
                System.err.println("Valid product name");
            }
        }while (true);
    }

    public void productPriceInput(Scanner scanner) {
        System.out.println("Enter product price: ");
        do {
            try{
                String productPrice = scanner.nextLine().trim();
                if (productPrice.isEmpty()){
                    System.err.println("Product price is empty");
                }else{
                    this.productPrice = new BigDecimal(productPrice);
                    break;
                }
            }catch (NumberFormatException e){
                System.err.println("Invalid product price");
            }catch (Exception e){
                System.err.println("Valid input product price not know!");
            }
        }while (true);
    }

    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productPrice=" + productPrice +
                '}';
    }
}
