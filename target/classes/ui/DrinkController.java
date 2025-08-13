package ui;

import entity.HoaDon;

public interface DrinkController {
    void setBill(HoaDon bill);
    void open();
    void fillCategories();
    void fillDrinks();
    void addDrinkToBill();
}
