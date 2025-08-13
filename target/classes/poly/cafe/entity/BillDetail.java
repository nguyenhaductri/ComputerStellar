/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.entity;

/**
 *
 * @author 6a3fs
 */

public class BillDetail {
    private Long Id;
    private Long BillId;
    private String DrinkId;
    private double UnitPrice;
    private double Discount;
    private int Quantity;
    private String drinkName;

    public BillDetail() {
    }

    public BillDetail(Long Id, Long BillId, String DrinkId, double UnitPrice, double Discount, int Quantity, String drinkName) {
        this.Id = Id;
        this.BillId = BillId;
        this.DrinkId = DrinkId;
        this.UnitPrice = UnitPrice;
        this.Discount = Discount;
        this.Quantity = Quantity;
        this.drinkName = drinkName;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long Id) {
        this.Id = Id;
    }

    public Long getBillId() {
        return BillId;
    }

    public void setBillId(Long BillId) {
        this.BillId = BillId;
    }

    public String getDrinkId() {
        return DrinkId;
    }

    public void setDrinkId(String DrinkId) {
        this.DrinkId = DrinkId;
    }

    public double getUnitPrice() {
        return UnitPrice;
    }

    public void setUnitPrice(double UnitPrice) {
        this.UnitPrice = UnitPrice;
    }

    public double getDiscount() {
        return Discount;
    }

    public void setDiscount(double Discount) {
        this.Discount = Discount;
    }

    public int getQuantity() {
        return Quantity;
    }

    public void setQuantity(int Quantity) {
        this.Quantity = Quantity;
    }

    public String getDrinkName() {
        return drinkName;
    }

    public void setDrinkName(String drinkName) {
        this.drinkName = drinkName;
    }
    
}
