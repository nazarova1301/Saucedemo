package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ColorButton {
    CART_COUNTER("rgba(226, 35, 26, 1)"),
    CHECKOUT_BUTTON("rgba(61, 220, 145, 1)");

    private final String displayColor;
}
