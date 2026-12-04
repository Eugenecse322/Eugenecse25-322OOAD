package controller;

public interface Navigator {
    void showLogin();
    void showRegister();
    void showDashboard();
    void showOpenAccount();
    void showAccount(AccountController controller);
}
