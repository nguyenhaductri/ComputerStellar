/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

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
    String createSql = "insert into HoaDonChiTiet (Mahoadon, Mamaytinh, Gia, Giamgia, Soluong) values (?, ?, ?, ?, ?)";
    String updateSql = "update HoaDonChiTiet set Gia = ?, Giamgia = ?, Soluong = ? where Ma = ?";
    String updateGiaSql = "update HoaDonChiTiet set Gia = ? where Ma = ?";
    String deleteSql = "delete from HoaDonChiTiet where Ma = ?";
    String findAllSql = "SELECT * FROM HoaDonChiTiet";
    String findByIdSql = "SELECT bd.*, d.name AS drinkName FROM BillDetails bd JOIN Drinks d ON d.Id=bd.DrinkId WHERE bd.Id=?";
    String findByBillIdSql = "SELECT bd.*, d.name AS drinkName FROM BillDetails bd JOIN Drinks d ON d.Id=bd.DrinkId WHERE bd.BillId=?";
    String findByDrinkIdSql = "SELECT bd.*, d.name AS drinkName FROM BillDetails bd JOIN Drinks d ON d.Id=bd.DrinkId WHERE bd.DrinkId=?";

    @Override
    public HoaDonChiTiet create(HoaDonChiTiet entity) {
    Object[] values = {
     entity.getMahoadon(),
     entity.getMamaytinh(),
     entity.getGia(),
     entity.getGiamgia(),
     entity.getSoluong()
    };
    XJdbc.executeUpdate(createSql, values);
    return entity;
    }

    @Override
    public void update(HoaDonChiTiet entity) {
    Object[] values = {
     entity.getGia(),
     entity.getGiamgia(),
     entity.getSoluong(),
     entity.getMa(),
    };
    XJdbc.executeUpdate(updateSql, values);
    }
    
    public void updategia(HoaDonChiTiet entity) {
    Object[] values = {
     entity.getGia(),
     entity.getMa(),
    };
    XJdbc.executeUpdate(updateGiaSql, values);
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
