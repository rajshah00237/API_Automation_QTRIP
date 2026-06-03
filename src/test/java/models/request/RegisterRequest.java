package models.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RegisterRequest {

    @JsonProperty("email")
    private String email;

    @JsonProperty("password")
    private String password;

    @JsonProperty("confirmpassword")
    private String confirmpassword;

    public RegisterRequest(String email, String password, String confirmpassword) {
        this.email = email;
        this.password = password;
        this.confirmpassword = confirmpassword;
    }

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getConfirmpassword() { return confirmpassword; }
}