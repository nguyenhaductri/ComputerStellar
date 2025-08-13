/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import dao.KhachHangDAO;
import java.util.List;
import entity.KhachHang;
import entity.NguoiDung;
import util.XJdbc;
import util.XQuery;
import dao.NguoiDungDAO;

/**
 *
 * @author 6a3fs
 */
public class KhachHangDAOImpl implements KhachHangDAO{
    private final String createSql = "insert into KhachHang(TenThat, SDT, Email,Diem) values (?,?,?,?)";
    private final String updateSql = "update KhachHang set  TenThat=?, SDT=?, Email=?, Diem=? where Ma=?";
    private final String updateDiemSql = "update KhachHang set Diem=? where Ma=?";
    private final String deleteSql = "delete from KhachHang where Ma=?";
    private final String findAllSql = "select * from KhachHang";
    private final String findAllNaSql = "select * from KhachHang WHERE Ma <> '1'";
    private final String findByIdSql = "select * from KhachHang where Ma=?";

//    @Override
    public KhachHang create(KhachHang entity) {
    Object[] values = {
//            entity.getMa(),
            entity.getTenthat(),
            entity.getSdt(),
            entity.getEmail(),
            entity.getDiem(),
        };
        System.out.println(createSql);
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }
//    @Override
    public void update(KhachHang entity) {
        Object[] values = {
            entity.getTenthat(),
            entity.getSdt(),
            entity.getEmail(),
            entity.getDiem(),
            entity.getMa(),
        };
        XJdbc.executeUpdate(updateSql, values);
    }
    public void updateDiem(KhachHang entity) {
        Object[] values = {
            entity.getDiem(),
            entity.getMa(),
        };
        XJdbc.executeUpdate(updateDiemSql, values);
    }
    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }
    @Override
    public List<KhachHang> findAll() {
        return XQuery.getBeanList(KhachHang.class, findAllSql);
    }
    public List<KhachHang> findAllNa() {
        return XQuery.getBeanList(KhachHang.class, findAllNaSql);
    }
    @Override
    public KhachHang findById(String id) {
        return XQuery.getSingleBean(KhachHang.class, findByIdSql, id);
    }
}
