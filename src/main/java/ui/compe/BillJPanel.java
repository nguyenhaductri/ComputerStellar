/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package ui.compe;

import dao.impl.ChiTietDAOImpl;
import entity.HoaDonChiTiet;
import java.awt.Color;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import ui.JFRAMETrangChu;
import dao.ChiTietDAO;
import util.XDialog;

/**
 *
 * @author Admin
 */
public class BillJPanel extends javax.swing.JPanel {

    /**
     * Creates new form NewJPanel
     */
    
    private JPanel parentPanel;
    boolean flag = true;
    public BillJPanel() {
        initComponents();
//        this.up();
    }
    public void setParentPanel(JPanel parent) {
        this.parentPanel = parent; // Gán giá trị cho parentPanel
    }
    public BillJPanel createCopy() {
        BillJPanel copy = new BillJPanel();
        copy.setParentPanel(this.parentPanel); // Gán parentPanel cho bản sao
        return copy;
    }
    public void create() {
        BillJPanel copy = createCopy();
        parentPanel.add(copy);// Thêm bản sao vào parentPanel
        parentPanel.revalidate(); // Cập nhật layout
        parentPanel.repaint(); // Vẽ lại parentPanel
    }
int Giamgia2;
int Soluong2;
int GioiHan2;
int Cosan2;
public void setLabelText(String Ten,String Ma,float Gia,String Anh,int GioiHan,int Soluong,int Giamgia,String Madetal,int Cosan) {
         String imagePath = "src/main/java/icons/" + Anh;
    BufferedImage image;

    try {
        image = ImageIO.read(new File(imagePath));
        int width = image.getWidth();
        int height = image.getHeight();
        int w = width / (height / 75);
        int h = height / (width / 75);

        // Kiểm tra Cosan và chuyển đổi hình ảnh thành trắng đen nếu cần
        if (Cosan <= 0) {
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
        jLabel6.setIcon(new ImageIcon(img));

    } catch (IOException ex) {
        ex.printStackTrace(); // Hiển thị lỗi nếu có
    }
    txtCosan.setText("Có Sẵn:"+Cosan);
//        System.out.println("1");
        txtTen.setText(Ten);
        txtMa.setText(Ma);
        txtMa2.setText(Madetal);
        String Giacuoi = String.format("%,.1f", Gia);

        txtGia.setText("₫"+Giacuoi);
        txtgia2.setText(Gia+"");
        Giamgia2 = Giamgia;
        Soluong2 = Soluong;
        GioiHan2 = GioiHan;
        Cosan2 = Cosan;
       
        this.setGia();
    }
JFRAMETrangChu frame = (JFRAMETrangChu) SwingUtilities.getWindowAncestor(this);
    public void setGia() {
//        JFRAMETrangChu frame = (JFRAMETrangChu) SwingUtilities.getWindowAncestor(this);
//        frame.filldiscount();
        txtgia2.getText();
        txtsoluong.getValue();
        float b =100 - (int) txtGiamGia.getValue();
        float a = (b/100);
        int c = (int) txtsoluong.getValue();
        float d = Float.valueOf(txtgia2.getText());
        float e = Float.valueOf(c);
        float q = d * c *a;
        String Giacuoi = String.format("%,.1f", q);
        giacuoi.setText("₫"+Giacuoi);
//        frame.updateGia();
        
    }
    public void update() {
        float b =100 - (int) txtGiamGia.getValue();
        float a = (b/100);
        float q = Float.valueOf(txtgia2.getText()) * (int) txtsoluong.getValue() *a;
            this.updatedetail(txtMa2.getText(),(double) q,txtGiamGia.getValue()+"",txtsoluong.getValue()+"");
            
        }
    
    ChiTietDAO daodetail = new ChiTietDAOImpl() {};
    List<HoaDonChiTiet> itemsdetail = List.of();
        public void updatedetail(String Ma,Double Gia,String GiamGia,String SoLuong) {
        HoaDonChiTiet entity = new HoaDonChiTiet();
        entity.setMa(Integer.parseInt(Ma));
        entity.setGia(Gia);
        entity.setGiamgia(Integer.parseInt(GiamGia));
        entity.setSoluong(Integer.parseInt(SoLuong));
        daodetail.update(entity);
    }
    private JFRAMETrangChu parentFrame;

    public void setParentFrame(JFRAMETrangChu frame) {
        this.parentFrame = frame;
    }

    public double getDonGia() {
        try {
            return Double.parseDouble(txtgia2.getText());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public int getSoLuong() {
        return (int) txtsoluong.getValue();
    }

    public int getGiamGia() {
        return (int) txtGiamGia.getValue();
    }
    
    public int getCosan() {
        return Cosan2;
    }
    
    public int getMa() {
        return Integer.parseInt(txtMa.getText()) ;
    }
    
    public boolean getflag() {
        return flag ;
    }
    
    public void disable() {
        txtsoluong.setEnabled(false);
        txtGiamGia.setEnabled(false);
    }

        
        // TODO add your handling code here:
        
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtgia2 = new javax.swing.JLabel();
        txtMa2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        txtGia = new javax.swing.JLabel();
        txtsoluong = new javax.swing.JSpinner();
        txtGiamGia = new javax.swing.JSpinner();
        giacuoi = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtTen = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtMa = new javax.swing.JLabel();
        txtCosan = new javax.swing.JLabel();

        txtgia2.setText("1000000");

        setBackground(new java.awt.Color(255, 255, 255));
        addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                formAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/icons/29AB355D - Copy - Copy.jpg"))); // NOI18N

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.GridLayout(1, 0, 5, 0));

        txtGia.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtGia.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        txtGia.setText("₫1,000,000");
        txtGia.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        jPanel1.add(txtGia);

        txtsoluong.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
        txtsoluong.setToolTipText("");
        txtsoluong.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                txtsoluongStateChanged(evt);
            }
        });
        jPanel1.add(txtsoluong);

        txtGiamGia.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));
        txtGiamGia.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                txtGiamGiaStateChanged(evt);
            }
        });
        jPanel1.add(txtGiamGia);

        giacuoi.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        giacuoi.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        giacuoi.setText("₫1,000,000");
        giacuoi.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        jPanel1.add(giacuoi);

        jLabel5.setFont(new java.awt.Font("Cambria Math", 0, 36)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("\t⋮");
        jLabel5.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabel5.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jLabel5.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jLabel5KeyPressed(evt);
            }
        });

        txtTen.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTen.setText("Intel Core i5-14600kf");

        jLabel1.setText("Xóa");
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });

        txtMa.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtMa.setText("SP123");

        txtCosan.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtCosan.setText("Có Sẵn:1000");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTen, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtMa, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCosan, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 435, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(txtTen)
                        .addGap(2, 2, 2)
                        .addComponent(txtMa, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2)
                        .addComponent(txtCosan, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel5KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jLabel5KeyPressed
// TODO add your handling code here:
    }//GEN-LAST:event_jLabel5KeyPressed

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        new InformationJDialog( frame, true,Integer.parseInt(txtMa.getText())).setVisible(true);// TODO add your handling code here:
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        
        if(txtsoluong.isEnabled()){
                JFRAMETrangChu frame = (JFRAMETrangChu) SwingUtilities.getWindowAncestor(this);
        frame.deletedetail(txtMa2.getText()); 
        }else{

        }
           // TODO add your handling code here:
    }//GEN-LAST:event_jLabel1MouseClicked

    private void txtsoluongStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_txtsoluongStateChanged
        JComponent editor = (JComponent) txtsoluong.getEditor();
        JSpinner.DefaultEditor defaultEditor = (JSpinner.DefaultEditor) editor;
        JTextField textField = defaultEditor.getTextField();
        int value = (Integer) txtsoluong.getValue();
        if (value > Cosan2) {
        if (editor instanceof JSpinner.DefaultEditor) {
            textField.setForeground(Color.RED); // Đặt màu chữ của JTextField thành đỏ
            flag = false;
        }
        }else{
        textField.setForeground(Color.BLACK);
        flag = true;
        }
        this.update();
        JFRAMETrangChu frame = (JFRAMETrangChu) SwingUtilities.getWindowAncestor(this);
        frame.dathem();
        frame.updateGia();
        frame.filldiscount();
        this.setGia();
        frame.setWidth2();
//        frame.setWidth2();
// TODO add your handling code here:
    }//GEN-LAST:event_txtsoluongStateChanged

    private void formAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_formAncestorAdded
                JComponent editor = (JComponent) txtsoluong.getEditor();
        JSpinner.DefaultEditor defaultEditor = (JSpinner.DefaultEditor) editor;
        JTextField textField = defaultEditor.getTextField();
//        int value = (Integer) txtsoluong.getValue();
        
//        int value1 = (Integer) txtGiamGia.getValue();
        
        this.update();
        JFRAMETrangChu frame = (JFRAMETrangChu) SwingUtilities.getWindowAncestor(this);
        
        txtGiamGia.setValue(Giamgia2);
        txtsoluong.setValue(Soluong2);
        if (Giamgia2 > GioiHan2) {
            txtGiamGia.setValue(GioiHan2);
        }
        if (Soluong2 > Cosan2) {
        if (editor instanceof JSpinner.DefaultEditor) {
            textField.setForeground(Color.RED); // Đặt màu chữ của JTextField thành đỏ
            flag = false;
        }
        }else{
        textField.setForeground(Color.BLACK);
        flag = true;
        }
        frame.dathem();
        frame.updateGia();
//        this.up();// TODO add your handling code here:
    }//GEN-LAST:event_formAncestorAdded

    private void txtGiamGiaStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_txtGiamGiaStateChanged
        int value = (Integer) txtGiamGia.getValue();
        if (value > GioiHan2) {
            txtGiamGia.setValue(GioiHan2);
            XDialog.alert("Đã Đạt Giới Hạn Giảm Giá");// Đảm bảo không lớn hơn 100
        }
        this.update();
        JFRAMETrangChu frame = (JFRAMETrangChu) SwingUtilities.getWindowAncestor(this);
        frame.updateGia();
        this.setGia();
        frame.setWidth2();// TODO add your handling code here:
    }//GEN-LAST:event_txtGiamGiaStateChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel giacuoi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel txtCosan;
    private javax.swing.JLabel txtGia;
    private javax.swing.JSpinner txtGiamGia;
    private javax.swing.JLabel txtMa;
    private javax.swing.JLabel txtMa2;
    private javax.swing.JLabel txtTen;
    private javax.swing.JLabel txtgia2;
    private javax.swing.JSpinner txtsoluong;
    // End of variables declaration//GEN-END:variables


}
