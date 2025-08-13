/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.entity;

import java.util.Date;


/**
 *
 * @author 6a3fs
 */

public class Bill {
    private Long Id;
    private String Username;
    private Integer CardId;
    private Date Checkin = new Date();
    private Date Checkout;
    private int Status;

    public Bill() {
    }

    public Bill(Long Id, String Username, Integer CardId, Date Checkout, int Status) {
        this.Id = Id;
        this.Username = Username;
        this.CardId = CardId;
        this.Checkout = Checkout;
        this.Status = Status;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long Id) {
        this.Id = Id;
    }

    public String getUsername() {
        return Username;
    }

    public void setUsername(String Username) {
        this.Username = Username;
    }

    public Integer getCardId() {
        return CardId;
    }

    public void setCardId(Integer CardId) {
        this.CardId = CardId;
    }

    public Date getCheckin() {
        return Checkin;
    }

    public void setCheckin(Date Checkin) {
        this.Checkin = Checkin;
    }

    public Date getCheckout() {
        return Checkout;
    }

    public void setCheckout(Date Checkout) {
        this.Checkout = Checkout;
    }

    public int getStatus() {
        return Status;
    }

    public void setStatus(int Status) {
        this.Status = Status;
    }
    public enum Status {
        Servicing, Completed, Canceled;
    }
    public static final String DATE_PATTERN = "HH:mm:ss dd-MM-yyyy";
}
