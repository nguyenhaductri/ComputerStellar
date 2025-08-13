package ui;

import entity.HoaDon;

public interface BillController {
    void setBill(HoaDon bill);
    void open();
    void close();
    void showDrinkJDialog();
    void removeDrinks();
    void updateQuantity();
    void checkout();
    void cancel();
}
