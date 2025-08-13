/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import java.util.Date;
import java.util.List;
import dao.BillDAO;
import entity.HoaDon;
import util.XAuth;
import util.XJdbc;
import util.XQuery;

/**
 *
 * @author 6a3fs
 */
public class BillDAOImpl implements BillDAO{
    private final String createSql = "INSERT INTO HoaDon(Nguoiban, Ngaytao, TrangThai) VALUES(?, ?, ?)";
    private final String createSql1 = "INSERT INTO HoaDon(Mahoadoncu ,Nguoiban ,Nguoimua, Ngaytao, Ngayban, TrangThai) VALUES(?,?, ?, ?, ?,?)";
    private final String updateSql = "UPDATE HoaDon SET Nguoiban=?, Nguoimua=?, Ngayban=?, TrangThai=? WHERE Ma=?";
    private final String update1Sql = "UPDATE HoaDon SET Nguoimua=?, Ngayban=?, TrangThai=? WHERE Ma=?";
    private final String update2Sql = "UPDATE HoaDon SET Ngayban=?, TrangThai=? WHERE Ma=?";
    private final String deleteByIdSql = "DELETE FROM HoaDon WHERE Ma=?";
    private final String deleteTrangThai = "DELETE FROM HoaDon WHERE TrangThai=?";

    private final String findAllSql = "SELECT * FROM HoaDon";
    private final String findByIdSql = findAllSql + " WHERE Ma=?";
    private final String findLastSql = findAllSql + " WHERE Ma IN(SELECT max(Ma) FROM Bills)";
    private final String findByUsernameSql = findAllSql + " WHERE Username=?";
    private final String findByCardIdSql = findAllSql + " WHERE CardId=?";
    private final String findServicing = findAllSql + " WHERE TrangThai=0";
    private final String findByUsernameAndTimeRangeSql = findAllSql + " WHERE Nguoiban=? AND Ngaytao BETWEEN ? AND ? ORDER BY Ngaytao DESC";
    private final String findByTimeRangeSql = findAllSql + " WHERE Ngayban BETWEEN ? AND ? ORDER BY Ngayban DESC";

    @Override
    public HoaDon create(HoaDon entity) {
        Object[] values = {
//            entity.getMahoadoncu(),
            entity.getNguoiban(),
            entity.getNgaytao(),
            entity.getTrangthai(),
        };
        XJdbc.executeUpdate(createSql, values);
//        return XQuery.getSingleBean(HoaDon.class, findLastSql);
        return null;
    }
    

    public void create1(HoaDon entity) {
        Object[] values = {
            entity.getMahoadoncu(),
            entity.getNguoiban(),
            entity.getNguoimua(),
            entity.getNgaytao(),
            entity.getNgayban(),
            entity.getTrangthai(),
        };
        XJdbc.executeUpdate(createSql1, values);
    }

    @Override
    public void update(HoaDon entity) {
        Object[] values = {
            entity.getNguoiban(),
            entity.getNguoimua(),
            entity.getNgayban(),
            entity.getTrangthai(),
            entity.getMa(),
        };
        XJdbc.executeUpdate(updateSql, values);
    }
        public void update1(HoaDon entity) {
        Object[] values = {
            entity.getNguoimua(),
            entity.getNgayban(),
            entity.getTrangthai(),
            entity.getMa()
        };
        XJdbc.executeUpdate(update1Sql, values);
    }
        public void update2(HoaDon entity) {
        Object[] values = {
            entity.getNgayban(),
            entity.getTrangthai(),
            entity.getMa()
        };
        XJdbc.executeUpdate(update2Sql, values);
    }

    @Override
    public void deleteById(Long id) {
        XJdbc.executeUpdate(deleteByIdSql, id);
    }
    public void deletetrangthai(int trangthai) {
        XJdbc.executeUpdate(deleteTrangThai,trangthai);
    }

    @Override
    public List<HoaDon> findAll() {
        return XQuery.getBeanList(HoaDon.class, findAllSql);
    }

    @Override
    public HoaDon findById(Long id) {
        return XQuery.getSingleBean(HoaDon.class, findByIdSql, id);
    }
    
    @Override
    public List<HoaDon> findByUsername(String username) {
        return XQuery.getBeanList(HoaDon.class, findByUsernameSql, username);
    }

    @Override
    public List<HoaDon> findByCardId(Integer cardId) {
        return XQuery.getBeanList(HoaDon.class, findByCardIdSql, cardId);
    }

    public List<HoaDon> findByUserAndTimeRange(int Ma, Date begin, Date end) {
//        String sql = "SELECT * FROM Bills " + " WHERE Username=? AND Checkin BETWEEN ? AND ?";
        return XQuery.getBeanList(HoaDon.class, findByUsernameAndTimeRangeSql, Ma, begin, end);
    }

    @Override
    public List<HoaDon> findByTimeRange(Date begin, Date end) {
        return XQuery.getBeanList(HoaDon.class, findByTimeRangeSql, begin, end);
    }

    @Override
    public HoaDon findServicingByCardId(Integer cardId) {
        HoaDon bill = XQuery.getSingleBean(HoaDon.class, findServicing);
        if (bill == null) {
//            HoaDon newBill = new HoaDon();
//            newBill.setCardId(cardId);
//            newBill.setCheckin(new Date());
//            newBill.setStatus(0);
//            newBill.setUsername(XAuth.user.getUsername());
//            bill = this.create(newBill);
        }
        return bill;
    }

    @Override
    public void deletetrangthai() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }



}
