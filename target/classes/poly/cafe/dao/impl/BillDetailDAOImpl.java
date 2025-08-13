/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.dao.impl;

import java.util.List;
import dao.BillDetailDAO;
import entity.HoaDonChiTiet;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author 6a3fs
 */
public class BillDetailDAOImpl implements BillDetailDAO{
    String createSql = "insert into BillDetails (BillId, DrinkId, UnitPrice, Discount, Quantity) values (?, ?, ?, ?, ?)";
    String updateSql = "update BillDetails set BillId = ?, DrinkId = ?, UnitPrice = ?, Discount = ?, Quantity = ? where Id = ?";
    String deleteSql = "delete from BillDetails where Id = ?";
    String findAllSql = "SELECT bd.*, d.name AS drinkName FROM BillDetails bd JOIN Drinks d ON d.Id=bd.DrinkId";
    String findByIdSql = "SELECT bd.*, d.name AS drinkName FROM BillDetails bd JOIN Drinks d ON d.Id=bd.DrinkId WHERE bd.Id=?";
    String findByBillIdSql = "SELECT bd.*, d.name AS drinkName FROM BillDetails bd JOIN Drinks d ON d.Id=bd.DrinkId WHERE bd.BillId=?";
    String findByDrinkIdSql = "SELECT bd.*, d.name AS drinkName FROM BillDetails bd JOIN Drinks d ON d.Id=bd.DrinkId WHERE bd.DrinkId=?";

    @Override
    public HoaDonChiTiet create(HoaDonChiTiet entity) {
    Object[] values = {
     entity.getBillId(),
     entity.getDrinkId(),
     entity.getUnitPrice(),
     entity.getDiscount(),
     entity.getQuantity()
    };
    XJdbc.executeUpdate(createSql, values);
    return entity;
    }

    @Override
    public void update(HoaDonChiTiet entity) {
    Object[] values = {
     entity.getBillId(),
     entity.getDrinkId(),
     entity.getUnitPrice(),
     entity.getDiscount(),
     entity.getQuantity(),
     entity.getId()
    };
    XJdbc.executeUpdate(updateSql, values);
    }

    @Override
    public void deleteById(Long id) {
    XJdbc.executeUpdate(deleteSql, id);
    }

    @Override
    public List<HoaDonChiTiet> findAll() {
    return XQuery.getBeanList(HoaDonChiTiet.class, findAllSql);
    }

    @Override
    public HoaDonChiTiet findById(Long id) {
    return XQuery.getSingleBean(HoaDonChiTiet.class, findByIdSql, id);
    }

    @Override
    public List<HoaDonChiTiet> findByBillId(Long billId) {
    return XQuery.getBeanList(HoaDonChiTiet.class, findByBillIdSql, billId);
    }

    @Override
    public List<HoaDonChiTiet> findByDrinkId(String drinkId) {
    return XQuery.getBeanList(HoaDonChiTiet.class, findByDrinkIdSql, drinkId);
    }
}
