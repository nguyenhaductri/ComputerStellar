/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.entity;



/**
 *
 * @author 6a3fs
 */

public class Card {
    private Integer Id;
    private int Status;

    public Card() {
    }

    public Card(Integer Id, int Status) {
        this.Id = Id;
        this.Status = Status;
    }

    public Integer getId() {
        return Id;
    }

    public void setId(Integer Id) {
        this.Id = Id;
    }

    public int getStatus() {
        return Status;
    }

    public void setStatus(int Status) {
        this.Status = Status;
    }
    public enum Status {
        Operating, Error, Lose;
    }
}
