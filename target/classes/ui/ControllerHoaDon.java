package ui;

import entity.HoaDon;

public interface ControllerHoaDon {
    void setBill(HoaDon bill);
    void open();
    void close();
    void showDrinkJDialog();
    void removeDrinks();
    void updateQuantity();
    void checkout();
    void cancel();
}
