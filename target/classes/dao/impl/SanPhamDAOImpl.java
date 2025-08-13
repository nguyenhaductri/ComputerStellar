/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao.impl;

import java.util.List;
import entity.SanPham;
import util.XJdbc;
import util.XQuery;
import dao.SanPhamDAO;

/*
 *
 * @author 6a3fs
 */
public abstract class SanPhamDAOImpl implements SanPhamDAO{
    private final String createSql = "insert into MayTinh values (?,?,?,?,?,?,?,?,?)";
    private final String updateSql = "update MayTinh set Ten = ?, Gia = ?, Giamgia = ?, Gioihan = ?, Anh = ?, Cosan = ?, Maloai = ?, Mota = ?, Hang = ? where Ma = ?";
    private final String update1Sql = "update MayTinh set Cosan = ? where Ma = ?";
    private final String deleteSql = "DELETE FROM MayTinh WHERE Ma=?";
    private final String findAllSql = "SELECT * FROM MayTinh";
    private final String findByIdSql = "…";
    private final String findByCategoryIdSql = "SELECT * FROM MayTinh WHERE Maloai=?";
    @Override
    public SanPham create(SanPham entity) {
        Object[] values ={
//            entity.getMa(),
            entity.getTen(),
            entity.getGia(),
            entity.getGiamgia(),
            entity.getGioihan(),
            entity.getAnh(),
            entity.getCosan(),
            entity.getMaloai(),
            entity.getMota(),
            entity.getHang(),
        };
        XJdbc.executeUpdate(createSql, values);
        return entity;
    }

    public void update1(SanPham entity) {
        
//        System.out.println(Cosan);
        Object[] values ={
           entity.getCosan(),
           entity.getMa()
        };
        XJdbc.executeUpdate(update1Sql, values);
    }
    
    public void update(SanPham entity) {
        Object[] values ={
            entity.getTen(),
            entity.getGia(),
            entity.getGiamgia(),
            entity.getGioihan(),
            entity.getAnh(),
            entity.getCosan(),
            entity.getMaloai(),
            entity.getMota(),
            entity.getHang(),
            entity.getMa(),
        };
        XJdbc.executeUpdate(updateSql, values);
    }
    
    @Override
    public void deleteById(String id) {
        XJdbc.executeUpdate(deleteSql, id);
    }
    @Override
    public List< SanPham> findAll() {
    return XQuery.getBeanList(SanPham.class, findAllSql);
    }
    @Override
    public SanPham findById(String id) {
    return XQuery.getSingleBean(SanPham.class, findByIdSql, id);
    }
    @Override
    public List<SanPham> findByCategoryId(String categoryId) {
    return XQuery.getBeanList(SanPham.class, findByCategoryIdSql, categoryId);
 } 
}
