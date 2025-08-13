/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package ui.manager;

import dao.impl.ChiTietDAOImpl;
import dao.impl.SanPhamDAOImpl;
import entity.SanPham;
import entity.HoaDonChiTiet;
import java.awt.CardLayout;
import java.util.ArrayList;
import java.util.List;
import ui.compe.AddBillJPanel;
import ui.compe.AddSearchJPanel;
import ui.compe.InformationJDialog;
import dao.ChiTietDAO;
import dao.SanPhamDAO;
import util.XDialog;

/**
 *
 * @author Admin
 */
public class JDialogThem extends javax.swing.JDialog {

    /**
     * Creates new form JDialogThem
     */
    CardLayout cardLayout;
    public JDialogThem(java.awt.Frame parent, boolean modal, int a) {
        super(parent, modal);
        initComponents();
//        System.out.println(a);
        txtMa.setText(a+"");
        cardLayout=(CardLayout)(jPanel1.getLayout());
        cardLayout.show(jPanel1, "jText");
        itemsdetail = daodetail.findAll();
        itemsdetail.forEach(item -> {
//            System.out.println(item.getMa());
            
            if(a == item.getMahoadon()){
            number.add(item.getMamaytinh());
            number2.add(item.getMamaytinh());
            }
        });
//        System.out.println("Numbers: " + number);
        this.SearchMa();
    }
ArrayList<Integer> number = new ArrayList<>();
ArrayList<Integer> number2 = new ArrayList<>();
    SanPhamDAO dao = new SanPhamDAOImpl() {};
    List<SanPham> items = List.of();
    
    ChiTietDAO daodetail = new ChiTietDAOImpl() {};
    List<HoaDonChiTiet> itemsdetail = List.of();
    
    public void SearchMa() {
        jPanel2.removeAll();
        items = dao.findAll();
        items.forEach(item -> {
            if((item.getMa()+"").contains(jTextField1.getText())){
                if(number.contains(item.getMa())){}else{
                    this.SearchNewJPanel(item.getTen(),item.getMa()+"",(float) item.getGia(),item.getGiamgia()+"",item.getGioihan()+"",item.getAnh(),item.getCosan()+"");
                }
            }
        });
        jPanel2.revalidate();// Cập nhật layout
        jPanel2.repaint();
//        Search();
    }
    
    public void SearchNewJPanel(String Ten,String Ma,float Gia,String GiamGia,String GioiHan,String Anh,String Cosan) {
        AddSearchJPanel newPanel = new AddSearchJPanel();
        newPanel.setLabelText(Ten,Ma, Gia, GiamGia,GioiHan, Anh, Cosan);
        jPanel2.add(newPanel);
        jPanel2.revalidate();// Cập nhật layout
        jPanel2.repaint(); // Vẽ lại jPanel1
    }
    
    public void showNewJPanel(String Ten,String Ma,float Gia,String Anh) {
        number.add(Integer.parseInt(Ma));
//        System.out.println("Numbers: " + number);
        AddBillJPanel newPanel = new AddBillJPanel();
        newPanel.setLabelText(Ten,Ma, Gia, Anh);
        jPanel3.add(newPanel);
        jPanel3.revalidate();// Cập nhật layout
        jPanel3.repaint(); // Vẽ lại jPanel1
        Search();
    }
    
    public void Xoa(String Ma) {
        int indexToRemove = number.indexOf(Integer.parseInt(Ma));
        number.remove(indexToRemove);
//        System.out.println("Numbers: " + number);
        Search();
    }
    
    public void InformationJDialog(int a) {
        new InformationJDialog((java.awt.Frame) getOwner(), true,a).setVisible(true);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtMa = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        jPanel11 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txtThap = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtCao = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel3 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mã", "Tên", "Giá" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jPanel1.setLayout(new java.awt.CardLayout());

        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField1KeyTyped(evt);
            }
        });
        jPanel1.add(jTextField1, "Ma");

        jLabel7.setText("Giá Thấp Nhất:");

        txtThap.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtThapMouseClicked(evt);
            }
        });
        txtThap.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtThapKeyTyped(evt);
            }
        });

        jLabel8.setText("Giá Cao Nhất:");

        txtCao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txtCaoMouseClicked(evt);
            }
        });
        txtCao.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCaoKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtThap, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtCao, javax.swing.GroupLayout.DEFAULT_SIZE, 163, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtCao, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txtThap)
        );

        jPanel1.add(jPanel11, "Gia");

        jLabel1.setText("Danh Sách");

        jLabel2.setText("Đã Thêm");

        jScrollPane1.setAutoscrolls(true);

        jPanel2.setAutoscrolls(true);
        jPanel2.setLayout(new java.awt.GridLayout(0, 1));
        jScrollPane1.setViewportView(jPanel2);

        jPanel3.setLayout(new java.awt.GridLayout(0, 1));
        jScrollPane2.setViewportView(jPanel3);

        jButton1.setText("Thêm");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1)
                    .addComponent(jScrollPane2)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jComboBox1)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyTyped
        this.Search();// TODO add your handling code here:
    }//GEN-LAST:event_jTextField1KeyTyped

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        this.setLocationRelativeTo(null);
        // TODO add your handling code here:
    }//GEN-LAST:event_formWindowOpened

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
//        number.remove(number2);
        number.removeIf(number2::contains);
//        System.out.println("Numbers: " + number);
//        System.out.println("Numbers2: " + number2);
        for (int i = 0; i < number.size(); i++) {
            this.create(number.get(i));
//            System.out.println(number.get(i)+"");
        }
        dispose();// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
                        String tim = jComboBox1.getSelectedItem().toString();

        if(tim.equals("Giá")){
            cardLayout.show(jPanel1, "Gia");
//            System.out.println(tim);
        }else{
//            System.out.println(tim);
            cardLayout.show(jPanel1, "Ma");
        }
        jTextField1.setText("");
        txtThap.setText("0");
        txtCao.setText("0");
        Search();// TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void txtThapMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtThapMouseClicked
// TODO add your handling code here:
    }//GEN-LAST:event_txtThapMouseClicked

    private void txtThapKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtThapKeyTyped
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
        if (txtThap.getText() == null || txtThap.getText().length() == 0) {
            txtThap.setText("0");
        }
        this.Search();
        // TODO add your handling code here:
    }//GEN-LAST:event_txtThapKeyTyped

    private void txtCaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtCaoMouseClicked
// TODO add your handling code here:
    }//GEN-LAST:event_txtCaoMouseClicked

    private void txtCaoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCaoKeyTyped
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
        if (txtCao.getText() == null || txtCao.getText().length() == 0) {
            txtCao.setText("0");
        }
        this.Search();
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCaoKeyTyped

    public void create(int a) {
        items = dao.findAll();
        items.forEach(item -> {
            if(item.getMa()==a){
                HoaDonChiTiet entity = new HoaDonChiTiet();
                entity.setMahoadon(Integer.parseInt(txtMa.getText()));
                entity.setMamaytinh(a);
                entity.setGia(item.getGia());
                entity.setGiamgia(0);
                entity.setSoluong(1);
                daodetail.create(entity);
            }
        });
    }
        public void Search() {
        String tim = jComboBox1.getSelectedItem().toString();
        if(tim.equals("Mã")){
            this.SearchMa();
        }else if(tim.equals("Tên")){
            this.SearchTen();  
        }else if(tim.equals("Giá")){
            
            thap = Float.parseFloat(txtThap.getText()) ;
        cao = Float.parseFloat(txtCao.getText()) ;
        if(thap>cao){
            XDialog.alert("Giá nhỏ nhất phải nhỏ hoặc bằng hơn giá cao nhất");
            txtThap.setText(txtCao.getText());
            thap = Float.parseFloat(txtThap.getText()) ;
            cao = Float.parseFloat(txtCao.getText()) ;
        }
            if(txtThap.getText().equals("0") && txtCao.getText().equals("0")){
                this.SearchMa();
            }else{
                
            SearchGia();
            }
            
        }
        
    }
            public void SearchTen() {
                
        jPanel2.removeAll();
        items = dao.findAll();
        items.forEach(item -> {
            if((item.getTen()+"").contains(jTextField1.getText())){
                if(number.contains(item.getMa())){}else{
                    
                    this.SearchNewJPanel(item.getTen(),item.getMa()+"",(float) item.getGia(),item.getGiamgia()+"",item.getGioihan()+"",item.getAnh(),item.getCosan()+"");
//                    System.out.println(item.getTen());
//                    System.out.println(jTextField1.getText());
                }
            }

        });
        jPanel2.revalidate();// Cập nhật layout
        jPanel2.repaint();
//        Search();
    }
        float thap = 0 ;
float cao = 0 ;
    public void SearchGia() {
        
        thap = Float.parseFloat(txtThap.getText()) ;
        cao = Float.parseFloat(txtCao.getText()) ;
        
        jPanel2.removeAll();
        items = dao.findAll();
        items.forEach(item -> {
            float a =(100-item.getGiamgia());
            float b =(a/100);

            float GiaCuoi = b* (float) item.getGia();
            if(GiaCuoi>=thap && cao>=GiaCuoi){
                if(number.contains(item.getMa())){}else{
                    this.SearchNewJPanel(item.getTen(),item.getMa()+"",(float) item.getGia(),item.getGiamgia()+"",item.getGioihan()+"",item.getAnh(),item.getCosan()+"");
                }
            }

        });
        jPanel2.revalidate();// Cập nhật layout
        jPanel2.repaint();
//        Search();
    }
    
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(JDialogThem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JDialogThem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JDialogThem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JDialogThem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                JDialogThem dialog = new JDialogThem(new javax.swing.JFrame(), true,1);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField txtCao;
    private javax.swing.JLabel txtMa;
    private javax.swing.JTextField txtThap;
    // End of variables declaration//GEN-END:variables


}
