/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author Lenovo
 */
public class UserError {
    private String userIDError = "";
    private String fullNameError = "";
    private String passwordError = "";
    private String confirmPasswordError = "";

    public UserError() {}
    // Getter & Setter
    public String getUserIDError() { return userIDError; }
    public void setUserIDError(String userIDError) { this.userIDError = userIDError; }
    public String getFullNameError() { return fullNameError; }
    public void setFullNameError(String fullNameError) { this.fullNameError = fullNameError; }
    public String getPasswordError() { return passwordError; }
    public void setPasswordError(String passwordError) { this.passwordError = passwordError; }
    public String getConfirmPasswordError() { return confirmPasswordError; }
    public void setConfirmPasswordError(String confirmPasswordError) { this.confirmPasswordError = confirmPasswordError; }
}
