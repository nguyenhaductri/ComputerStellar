/*
 * 
 * 
 */
package ui.manager;

import dao.KhachHangDAO;
import dao.LichSuDAO;
import dao.impl.HoaDonDAOImpl;
import dao.impl.ChiTietDAOImpl;
import dao.impl.KhachHangDAOImpl;
import dao.impl.NguoiDungDAOImpl;
import entity.HoaDon;
import entity.HoaDonChiTiet;
import entity.KhachHang;
import entity.NguoiDung;
import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.RowSorter;
import javax.swing.SortOrder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import dao.HoaDonDAO;
import dao.ChiTietDAO;
import dao.NguoiDungDAO;

/**
 *
 * @author jgvdxfsdfxg
 */
public class JDialogLichSu extends javax.swing.JDialog {

    /**
     * Creates new form JDialogLichSu
     */
    private long maGoc;
    
    HoaDonDAO daobill = new HoaDonDAOImpl();
    List<HoaDon> itemsbill = List.of();
    
    private LichSuDAO dao = new LichSuDAO();
    
    
    ChiTietDAO daodetail = new ChiTietDAOImpl() {};
    List<HoaDonChiTiet> itemsdetail = List.of();
    
        KhachHangDAO daocus = new KhachHangDAOImpl();
    List<KhachHang> itemscus = List.of();
    
    NguoiDungDAO daouse = new NguoiDungDAOImpl();
    List<NguoiDung> itemsuse = List.of();
    
    

    public JDialogLichSu(Frame parent, long maGoc) {
        super(parent, true);
        initComponents();
        setLocationRelativeTo(parent);
        this.maGoc = maGoc;
        fillTable();
        arrange();
    }
    
    public void arrange() {
        DefaultTableModel model = (DefaultTableModel) tblLichSu.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        tblLichSu.setRowSorter(sorter);
        List<RowSorter.SortKey> sortKeys = new ArrayList<>();
        sortKeys.add(new RowSorter.SortKey(4, SortOrder.DESCENDING));
        sorter.setSortKeys(sortKeys);
    }
     boolean flag = false;
float Gia = 0;
    private void fillTable() {
//        daobill.deletetrangthai(0);
        DefaultTableModel model = (DefaultTableModel) tblLichSu.getModel();
        model.setRowCount(0);

        List<HoaDon> list = dao.getLichSu(maGoc);
//        List<HoaDon> list2 = dao.getGoc(maGoc);
        
        HoaDon hd1 = new HoaDonDAOImpl().findById(maGoc);
        
//        itemsbill = daobill.findAll();
        
        itemsdetail = daodetail.findAll();
       
        itemscus = daocus.findAll();
       
        itemsuse = daouse.findAll();
        
            itemscus.forEach(itemcus -> {
                itemsuse.forEach(itemuse -> { 
                if(hd1.getNguoiban()==itemuse.getMa() && (hd1.getNguoimua()==itemcus.getMa()|| hd1.getNguoimua()==0) ){
            if (flag == false) {
                    System.err.println(hd1.getMa()); ;
            String a;
            if(hd1.getTrangthai() == 1){
                a = "Đã Thanh Toán";
            }else if(hd1.getTrangthai() == 2){
                a = "Đã Hủy";
            }else{
                a = "Đã Hủy";
            }
            itemsdetail.forEach(itemdetail -> {
                if(itemdetail.getMahoadon()==hd1.getMa()){
                    Gia += itemdetail.getGia();
                }
            });
            String Giacuoi = String.format("%,.1f", Gia);
            Gia = 0;
            String b ;
            if(hd1.getNguoimua()==itemcus.getMa()){
                    b=itemcus.getTenthat();
            }else{
            b = "";
            }
            Object[] row = {
                hd1.getMa(),
                itemuse.getTenthat(),
                b,
                hd1.getNgaytao(),
                hd1.getNgayban(),
                a,
                ("₫"+Giacuoi),
            };
            model.addRow(row);
            flag = true;
            }}
            });
            });
//            if(hd.getTrangthai() == 1 || hd.getTrangthai() == 2){
            

//        }
        
        for (HoaDon hd : list) {
            itemscus.forEach(itemcus -> {
                itemsuse.forEach(itemuse -> {
                if(hd.getNguoiban()==itemuse.getMa() && (hd.getNguoimua()==itemcus.getMa() ) ){
                    if(hd.getTrangthai() == 1 || hd.getTrangthai() == 2){
            String a;
            if(hd.getTrangthai() == 1){
                a = "Đã Thanh Toán";
            }else{
                a = "Đã Hủy";
            }
            itemsdetail.forEach(itemdetail -> {
                if(itemdetail.getMahoadon()==hd.getMa()){
                    Gia += itemdetail.getGia();
                }
            });
            String Giacuoi = String.format("%,.1f", Gia);
            Gia = 0;
            Object[] row = {
                hd.getMa(),
                itemuse.getTenthat(),
                                    itemcus.getTenthat(),
                hd.getNgaytao(),
                hd.getNgayban(),
                a,
                ("₫"+Giacuoi),
            };
            model.addRow(row);
        }
                }
                });
            });
            
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblLichSu = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        tblLichSu.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã Chỉnh Sửa", "Người bán", "Khách hàng", "Ngày tạo phiếu", "Ngày thanh toán/sửa", "Trạng thái", "Doanh Thu"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblLichSu.setRowHeight(25);
        tblLichSu.setRowMargin(1);
        tblLichSu.setSelectionBackground(new java.awt.Color(255, 255, 0));
        tblLichSu.setSelectionForeground(new java.awt.Color(255, 0, 0));
        tblLichSu.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tblLichSu.setShowGrid(true);
        tblLichSu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblLichSuMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblLichSu);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 854, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 842, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 471, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 459, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblLichSuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblLichSuMouseClicked
        // TODO add your handling code here:
        if (evt.getClickCount() == 2) {
                    int row = tblLichSu.getSelectedRow();
        if (row != -1) {
            int ma = (int) tblLichSu.getValueAt(row, 0);
            selectedBill = new HoaDonDAOImpl().findById((long) ma);
            this.dispose();

        }
        }
    }//GEN-LAST:event_tblLichSuMouseClicked

    private HoaDon selectedBill;

    public HoaDon getSelectedBill() {
        return selectedBill;
    }

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblLichSu;
    // End of variables declaration//GEN-END:variables
}
