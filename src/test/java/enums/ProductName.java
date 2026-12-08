package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ProductName {
    PRODUCT_1("Sauce Labs Backpack"),
    PRODUCT_2("Sauce Labs Bike Light"),
    PRODUCT_3("Sauce Labs Bolt T-Shirt"),
    PRODUCT_4("Sauce Labs Fleece Jacket"),
    PRODUCT_5("Sauce Labs Onesie"),
    PRODUCT_6("Test.allTheThings() T-Shirt (Red)");

    private final String productName;
}
