/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package ui.compe;

import java.awt.Color;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import ui.JFRAMETrangChu;
import ui.manager.JDialogThem;

/**
 *
 * @author Admin
 */
public class SearchJPanel extends javax.swing.JPanel {

    /**
     * Creates new form NewJPanel
     */
    private JPanel parentPanel;
    public SearchJPanel() {
        initComponents();
    }
    public void setParentPanel(JPanel parent) {
        this.parentPanel = parent; // Gán giá trị cho parentPanel
    }
    public SearchJPanel createCopy() {
        SearchJPanel copy = new SearchJPanel();
        copy.setParentPanel(this.parentPanel); // Gán parentPanel cho bản sao
        return copy;
    }
    public void setLabelText(String Ten,String Ma,float Gia,String GiamGia,String GioiHan,String Anh,String Cosan) {
            ImageIcon originalIcon = new ImageIcon("src/main/java/icons/" + Anh);
    String imagePath = "src/main/java/icons/" + Anh;
    anh2.setText(Anh);
    BufferedImage image;
    txtGioiHan.setText(GioiHan);
    
    try {
        image = ImageIO.read(new File(imagePath));
        int width = image.getWidth();
        int height = image.getHeight();
        int w = width / (height / 55);
        int h = height / (width / 55);
        
        // Kiểm tra Cosan và chuyển đổi hình ảnh thành trắng đen nếu cần
        if (Float.parseFloat(Cosan) <= 0) {
            // Chuyển đổi hình ảnh thành trắng đen
            BufferedImage bwImage = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY);
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    Color color = new Color(image.getRGB(x, y));
                    int grayValue = (int) (0.299 * color.getRed() + 0.587 * color.getGreen() + 0.114 * color.getBlue());
                    bwImage.setRGB(x, y, new Color(grayValue, grayValue, grayValue).getRGB());
                }
            }
            image = bwImage; // Sử dụng hình ảnh trắng đen
        }

        // Tạo đối tượng Image từ BufferedImage
        Image img = image.getScaledInstance(w, h, Image.SCALE_SMOOTH);
        anh.setIcon(new ImageIcon(img));
        
    } catch (IOException ex) {
        ex.printStackTrace();
    }
        txtTen.setText(Ten);
        txtMa.setText(Ma);
        txtCosan.setText("Có Sẵn:"+Cosan);
        Cosan2.setText(Cosan);
        String GiaDau = String.format("%,.1f", Gia);
        float a =(100-Integer.parseInt(GiamGia));
        float b =(a/100);
//        System.out.printf(Ten+":"+b+" ");
        String GiaCuoi = String.format("%,.1f", b*Gia);
        if (GiamGia == null || GiamGia.isEmpty() || GiamGia.equals("0")) {
        txtGia.setText("<html><span style='font-size:12px;'><s></s></span>  <span style='font-size:14px;'>₫"+GiaCuoi+"</span></html>");
    } else {
        txtGia.setText("<html><span style='font-size:12px;'><s>₫"+GiaDau+"</s></span>  <span style='font-size:14px;'>₫"+GiaCuoi+"</span></html>");
    }
        Gia2.setText((b*Gia)+"");
    }


    public void create() {
        JFRAMETrangChu frame = (JFRAMETrangChu) SwingUtilities.getWindowAncestor(this);
        System.out.println("1");
        frame.showNewJPanel(txtTen.getText(),txtMa.getText(),Float.valueOf(Gia2.getText()),txtGioiHan.getText(),anh2.getText(),Cosan2.getText()); // Gán parentPanel cho bản sao
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Cosan2 = new javax.swing.JLabel();
        Gia2 = new javax.swing.JLabel();
        anh2 = new javax.swing.JLabel();
        txtGioiHan = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        anh = new javax.swing.JLabel();
        txtGia = new javax.swing.JLabel();
        txtTen = new javax.swing.JLabel();
        txtMa = new javax.swing.JLabel();
        txtCosan = new javax.swing.JLabel();

        Cosan2.setText("jLabel1");

        Gia2.setText("jLabel8");

        anh2.setText("jLabel1");

        txtGioiHan.setText("jLabel1");

        setBackground(new java.awt.Color(255, 255, 255));
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                formMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                formMouseExited(evt);
            }
        });
        setLayout(new java.awt.CardLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel2MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel2MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel2MouseExited(evt);
            }
        });

        anh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/29AB355D - Copy - Copy - Copy.jpg"))); // NOI18N

        txtGia.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        txtGia.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        txtGia.setText("<html><span style='font-size:12px;'><s>₫5,000,000</s></span>  <span style='font-size:14px;'>₫1,000,000</span></html>");
        txtGia.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        txtGia.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);

        txtTen.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtTen.setText("Intel Core i5-14600kf");

        txtMa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtMa.setText("SP123");

        txtCosan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCosan.setText("Có Sẵn:1000");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(anh, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtTen, javax.swing.GroupLayout.PREFERRED_SIZE, 274, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 23, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtCosan)
                        .addGap(13, 13, 13)
                        .addComponent(txtGia))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtMa)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(5, 5, 5))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(anh, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(6, 6, 6)
                .addComponent(txtTen, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(7, 7, 7)
                        .addComponent(txtCosan))
                    .addComponent(txtGia, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(txtMa))
        );

        add(jPanel2, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void formMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseEntered
        jPanel2.setBackground(new Color(173, 216, 230));
    }//GEN-LAST:event_formMouseEntered

    private void formMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseExited
        jPanel2.setBackground(Color.WHITE);
    }//GEN-LAST:event_formMouseExited

    private void jPanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseClicked
        this.create();
//        frame.showNewJPanel();// TODO add your handling code here:
    }//GEN-LAST:event_jPanel2MouseClicked

    private void jPanel2MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseEntered
        this.taomau();// TODO add your handling code here:
    }//GEN-LAST:event_jPanel2MouseEntered

    private void jPanel2MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseExited
        this.xoamau();// TODO add your handling code here:
    }//GEN-LAST:event_jPanel2MouseExited
    public void taomau() {                                    
        jPanel2.setBackground(new Color(173, 216, 230));// TODO add your handling code here:
    }
    public void xoamau() {                                    
        jPanel2.setBackground(Color.WHITE);// TODO add your handling code here:
    }
   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Cosan2;
    private javax.swing.JLabel Gia2;
    private javax.swing.JLabel anh;
    private javax.swing.JLabel anh2;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel txtCosan;
    private javax.swing.JLabel txtGia;
    private javax.swing.JLabel txtGioiHan;
    private javax.swing.JLabel txtMa;
    private javax.swing.JLabel txtTen;
    // End of variables declaration//GEN-END:variables
}
