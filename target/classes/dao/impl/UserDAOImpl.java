/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import java.util.List;
import dao.UserDAO;
import entity.NguoiDung;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author 6a3fs
 */
public class UserDAOImpl implements UserDAO{
    private final String createSql = "insert into NguoiDung(TenDangNhap, TenThat, SDT, Email, MatKhau, Avata ,VaiTro,KichHoat) values (?,?,?,?,?,?,?,?)";
    private final String updateSql = "update NguoiDung set  TenDangNhap=?, TenThat=?, SDT=?, Email=?, MatKhau=?, Avata=?, VaiTro=?, KichHoat=? where Ma=?";
    private final String deleteSql = "delete from NguoiDung where Ma=?";
    private final String findAllSql = "select * from NguoiDung";
    private final String findByIdSql = "select * from NguoiDung where TenDangNhap=?";

    @Override
    public NguoiDung create(NguoiDung entity) {
    Object[] values = {
            entity.getTendangnhap(),
            entity.getTenthat(),
            entity.getSdt(),
            entity.getEmail(),
            entity.getMatkhau(),
            entity.getAvata(),
            entity.getVaitro(),
            entity.isKichhoat(),
        };
    System.out.println(createSql);
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }
    @Override
    public void update(NguoiDung entity) {
        Object[] values = {
            entity.getTendangnhap(),
            entity.getTenthat(),
            entity.getSdt(),
            entity.getEmail(),
            entity.getMatkhau(),
            entity.getAvata(),
            entity.getVaitro(),
            entity.isKichhoat(),
            entity.getMa(),
        };
        XJdbc.executeUpdate(updateSql, values);
    }
    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }
    @Override
    public List< NguoiDung> findAll() {
        return XQuery.getBeanList(NguoiDung.class, findAllSql);
    }
    @Override
    public NguoiDung findById(String id) {
        return XQuery.getSingleBean(NguoiDung.class, findByIdSql, id);
    }
}
