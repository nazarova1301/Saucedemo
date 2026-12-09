package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum LoginCase {
    LOCKED_USER("locked_out_user", "secret_sauce",
            "Epic sadface: Sorry, this user has been locked out."),
    INCORRECT_LOGIN("Standard_user", "secret_sauce",
            "Epic sadface: Username and password do not match any user in this service"),
    EMPTY_USERNAME("", "secret_sauce", "Epic sadface: Username is required"),
    EMPTY_PASSWORD("standard_user", "", "Epic sadface: Password is required");

    private final String userName;
    private final String password;
    private final String errorMessage;
}
