/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

import dao.KhachHangDAO;
import dao.impl.HoaDonDAOImpl;
import dao.impl.ChiTietDAOImpl;
import dao.impl.SanPhamDAOImpl;
import dao.impl.KhachHangDAOImpl;
import entity.SanPham;
import entity.HoaDon;
import entity.HoaDonChiTiet;
import entity.KhachHang;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Frame;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;
import ui.compe.BillJPanel;
import ui.compe.SearchJPanel;
import ui.manager.JDialogQuanLyHoaDon;
import ui.manager.JDialogQuanLyLoai;
import ui.manager.JDialogQuanLySanPham;
import ui.manager.JDialogThongKe;
import ui.manager.JDialogQuanLyNguoiDung;
import util.XAuth;
import util.XDialog;
import dao.HoaDonDAO;
import dao.ChiTietDAO;
import dao.SanPhamDAO;

/**
 *
 * @author Admin
 */
public class JFRAMETrangChu extends javax.swing.JFrame {

    /**
     * Creates new form JFRAMETrangChu
     */
    Boolean flag = false;
    private ui.compe.BillJPanel BillJPanel;
    private ui.compe.SearchJPanel SearchJPanel;
    int dai;
    CardLayout cardLayout;
    
    ArrayList<Integer> numbers = new ArrayList<>();
    
    public JFRAMETrangChu() {
        
        initComponents();
        if(XAuth.user.getVaitro()==2){
            jPanel12.setVisible(false);
        }
        reupdate();
        cardLayout=(CardLayout)(jPanel2.getLayout());
        cardLayout.show(jPanel2, "jText");
        this.setWidth2();
//        jScrollPane1.setSize(0,226);
        dai = jPanel2.getWidth();
//        System.out.println(dai+"");
        this.setLocationRelativeTo(null);
        lblFullname.setText(XAuth.user.getTenthat());
        lblFullname1.setText("ID:"+XAuth.user.getMa());
        jScrollPane1.setVisible(true);
        BillJPanel = new ui.compe.BillJPanel();
        BillJPanel.setParentPanel(jPanel10);
        SearchJPanel = new ui.compe.SearchJPanel();
        SearchJPanel.setParentPanel(jPanel8);
        ImageIcon originalIcon = new ImageIcon("src/main/java/icons/"+XAuth.user.getAvata());
        String imagePath="src/main/java/icons/"+XAuth.user.getAvata();
        BufferedImage image;
        this.Search();
        try {
            image = ImageIO.read(new File(imagePath));
            int width = image.getWidth();
            int height = image.getHeight();
            int w = width/(height/50);
            int h = height/(width/50);
        Image img = originalIcon.getImage();
        if(width>height){
            Image scaledImg = img.getScaledInstance(w, 50, Image.SCALE_SMOOTH);
            lblPhoto.setIcon(new ImageIcon(scaledImg));
        }else{
            Image scaledImg = img.getScaledInstance(50, h, Image.SCALE_SMOOTH);
            lblPhoto.setIcon(new ImageIcon(scaledImg));
        }} catch (IOException ex) {}
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        lblTongThanhToan = new javax.swing.JLabel();
        lblGiamGia = new javax.swing.JLabel();
        lblTongTien = new javax.swing.JLabel();
        jToggleButton1 = new javax.swing.JToggleButton();
        jButton1 = new javax.swing.JButton();
        pnlmenu = new javax.swing.JPanel();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jSeparator3 = new javax.swing.JSeparator();
        jSeparator4 = new javax.swing.JSeparator();
        jLabel9 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton17 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel8 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jSeparator1 = new javax.swing.JSeparator();
        jPanel3 = new javax.swing.JPanel();
        lblPhoto = new javax.swing.JLabel();
        lblFullname = new javax.swing.JLabel();
        lblFullname1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtDht = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jSeparator2 = new javax.swing.JSeparator();
        jPanel5 = new javax.swing.JPanel();
        btnKhacHang = new javax.swing.JButton();
        jButton12 = new javax.swing.JButton();
        jButton14 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        jTextField7 = new javax.swing.JTextField();
        jSeparator6 = new javax.swing.JSeparator();
        jLabel6 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txtMadon = new javax.swing.JTextField();
        txtNgayTao = new javax.swing.JTextField();
        jTextField12 = new javax.swing.JTextField();
        cboTen = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        cboMa = new javax.swing.JComboBox<>();
        cboSDT = new javax.swing.JComboBox<>();
        cboMail = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        jTextField8 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jSeparator5 = new javax.swing.JSeparator();
        jPanel6 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        lblTongThanhToan1 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        jPanel11 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        txtThap = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtCao = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jPanel10 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel11 = new javax.swing.JLabel();

        lblTongThanhToan.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTongThanhToan.setForeground(new java.awt.Color(255, 0, 0));
        lblTongThanhToan.setText("₫0");

        lblGiamGia.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblGiamGia.setText("-₫0");

        lblTongTien.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTongTien.setText("₫0");

        jToggleButton1.setText("jToggleButton1");
        jToggleButton1.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                jToggleButton1StateChanged(evt);
            }
        });

        jButton1.setText("jButton1");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                formMouseClicked(evt);
            }
        });
        addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                formComponentResized(evt);
            }
        });
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pnlmenu.setBackground(new java.awt.Color(255, 255, 255));
        pnlmenu.setAutoscrolls(true);
        pnlmenu.setCursor(new java.awt.Cursor(java.awt.Cursor.SE_RESIZE_CURSOR));
        pnlmenu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton5.setText("Quản Lý Tài Khoản");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        pnlmenu.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 51, 186, 41));

        jButton6.setText("Lịch Sử Bán Hàng");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        pnlmenu.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 98, 186, 39));

        jSeparator3.setForeground(new java.awt.Color(0, 0, 0));
        jSeparator3.setOrientation(javax.swing.SwingConstants.VERTICAL);
        pnlmenu.add(jSeparator3, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, -1, 420));
        pnlmenu.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 143, 186, -1));

        jLabel9.setFont(new java.awt.Font("Consolas", 0, 48)); // NOI18N
        jLabel9.setText("x");
        jLabel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel9MouseClicked(evt);
            }
        });
        pnlmenu.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 6, -1, 33));

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setLayout(new java.awt.GridLayout(0, 1, 0, 8));

        jButton7.setText("Quản Lý Doanh Thu");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel12.add(jButton7);

        jButton8.setText("Quản Lý Hóa Đơn");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        jPanel12.add(jButton8);

        jButton9.setText("Quản Lý Loại Sản Phẩm");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        jPanel12.add(jButton9);

        jButton17.setText("Quản Lý Sản Phẩm");
        jButton17.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton17ActionPerformed(evt);
            }
        });
        jPanel12.add(jButton17);

        jButton11.setText("Quản Lý Nhân Viên");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        jPanel12.add(jButton11);

        pnlmenu.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 152, 186, 262));

        getContentPane().add(pnlmenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(1004, 0, 0, -1));

        jScrollPane1.setViewportBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jPanel8.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jPanel8MouseReleased(evt);
            }
        });
        jPanel8.setLayout(new java.awt.GridLayout(0, 1));
        jScrollPane1.setViewportView(jPanel8);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 46, 0, 226));

        jPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel1MouseClicked(evt);
            }
        });

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);

        lblPhoto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPhoto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/poly/cafe/icon/refresh.png"))); // NOI18N
        lblPhoto.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 51, 51), 1, true));
        lblPhoto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblPhotoMouseClicked(evt);
            }
        });

        lblFullname.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblFullname.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblFullname.setText("Nguyễn Văn Tèo");

        lblFullname1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblFullname1.setText("ID:123456789");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFullname, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFullname1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPhoto, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblPhoto, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(lblFullname)
                        .addGap(1, 1, 1)
                        .addComponent(lblFullname1)))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jLabel1.setText("Họ Tên:");

        jLabel2.setText("Số Điện Thoại:");

        jLabel3.setText("Email:");

        jLabel4.setText("Điểm Hiện Tại:");

        jLabel5.setText("Điểm Sau Khi Thanh Toán:");

        txtDht.setEditable(false);

        jTextField6.setEditable(false);

        jPanel5.setLayout(new java.awt.GridLayout(2, 2, 5, 5));

        btnKhacHang.setText("<html>Danh Sách<br>Khách Hàng</html>");
        btnKhacHang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKhacHangActionPerformed(evt);
            }
        });
        jPanel5.add(btnKhacHang);

        jButton12.setText("<html>Tạo Hóa<br>Đơn Mới</html>");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton12);

        jButton14.setText("<html>Danh Sách<br>Đặt Trước</html>");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton14);

        jButton10.setText("<html>Đặt Trước<br>Đơn Hàng</html>");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton10);

        jButton3.setText("Hủy Đơn");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton3);

        jButton4.setText("Thanh Toán");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel5.add(jButton4);

        jLabel10.setText("Tiền Mặt Đã Nhận:");

        jTextField7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField7ActionPerformed(evt);
            }
        });
        jTextField7.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField7KeyTyped(evt);
            }
        });

        jLabel6.setText("Mã Đơn:");

        jLabel13.setText("Ngày Tạo Đơn:");

        jLabel14.setText("Ngày Thanh Toán:");

        txtMadon.setEditable(false);

        txtNgayTao.setEditable(false);

        jTextField12.setEditable(false);

        cboTen.setEditable(true);
        cboTen.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cboTenItemStateChanged(evt);
            }
        });

        jLabel12.setText("Mã:");

        cboMa.setEditable(true);
        cboMa.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cboMaItemStateChanged(evt);
            }
        });
        cboMa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                cboMaMousePressed(evt);
            }
        });
        cboMa.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cboMaKeyTyped(evt);
            }
        });

        cboSDT.setEditable(true);
        cboSDT.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cboSDTItemStateChanged(evt);
            }
        });

        cboMail.setEditable(true);
        cboMail.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cboMailItemStateChanged(evt);
            }
        });

        jLabel15.setText("Tiền Thừa:");

        jTextField8.setEditable(false);
        jTextField8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField8ActionPerformed(evt);
            }
        });

        jButton2.setText("Tính");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator2)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMadon))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNgayTao))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jSeparator6)
                        .addContainerGap())
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField12))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cboMa, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jLabel5))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField6)
                            .addComponent(txtDht, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cboSDT, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cboMail, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cboTen, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel10)
                            .addComponent(jLabel15))
                        .addGap(47, 47, 47)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTextField7)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtMadon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(txtNgayTao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(cboMa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cboTen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cboSDT, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cboMail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtDht, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTongThanhToan1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        lblTongThanhToan1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTongThanhToan1.setText("<html>₫0.0 - ₫0.0 =<span style='font-size:35px;'><b><span style='color: red;'>₫0.0</b></span></span></html>         ");
        lblTongThanhToan1.setToolTipText("");
        lblTongThanhToan1.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        lblTongThanhToan1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lblTongThanhToan1.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(309, 309, 309)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addComponent(lblTongThanhToan1)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTongThanhToan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mã", "Tên", "Giá" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jComboBox1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jComboBox1KeyPressed(evt);
            }
        });

        jPanel2.setLayout(new java.awt.CardLayout());

        jTextField1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTextField1MouseClicked(evt);
            }
        });
        jTextField1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jTextField1KeyTyped(evt);
            }
        });
        jPanel2.add(jTextField1, "Ma");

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
                .addComponent(txtCao, javax.swing.GroupLayout.DEFAULT_SIZE, 199, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtCao, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txtThap)
        );

        jPanel2.add(jPanel11, "Gia");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel10.addMouseWheelListener(new java.awt.event.MouseWheelListener() {
            public void mouseWheelMoved(java.awt.event.MouseWheelEvent evt) {
                jPanel10MouseWheelMoved(evt);
            }
        });
        jPanel10.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel10MouseClicked(evt);
            }
        });
        jPanel10.setLayout(new java.awt.GridLayout(0, 1));
        jScrollPane2.setViewportView(jPanel10);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Sản Phẩm", "", "Giá Bán", "Số Lượng", "Giảm Giá", "Đơn Giá"
            }
        ));
        jScrollPane3.setViewportView(jTable2);

        jLabel11.setFont(new java.awt.Font("Bookman Old Style", 0, 48)); // NOI18N
        jLabel11.setText("≡");
        jLabel11.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel11MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jSeparator5)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel11)
                        .addGap(6, 6, 6)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(13, 13, 13)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents
    public void showNewJPanel2() {
        jPanel10.revalidate(); // Cập nhật layout
        jPanel10.repaint(); // Vẽ lại jPanel1
    }
    private void lblPhotoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblPhotoMouseClicked

// TODO add your handling code here:
    }//GEN-LAST:event_lblPhotoMouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        new JDialogTaiKhoan((java.awt.Frame) getOwner(), true).setVisible(true);
        
// TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        new JDialogLichSu((java.awt.Frame) getOwner(), true).setVisible(true);
//        pnlmenu.setSize(170,400);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        new JDialogThongKe((java.awt.Frame) getOwner(), true).setVisible(true);// TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        new JDialogQuanLyHoaDon((java.awt.Frame) getOwner(), true).setVisible(true);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        new JDialogQuanLyLoai((java.awt.Frame) getOwner(), true).setVisible(true);// TODO add your handling code here:
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        new JDialogQuanLyNguoiDung((java.awt.Frame) getOwner(), true).setVisible(true);// TODO add your handling code here:
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jLabel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel9MouseClicked
    pnlmenu.setSize(0,490);        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel9MouseClicked

    private void jPanel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseClicked
        this.Search();
        pnlmenu.setSize(0,490);
        jScrollPane1.setSize(0,226);
        this.setWidth2();
        
//        jScrollPane1.setVisible(false);
// TODO add your handling code here:
    }//GEN-LAST:event_jPanel1MouseClicked

    private void jTextField7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField7ActionPerformed
//        if (!Character.isDigit(evt.getKeyChar())) {
//            evt.consume();
//        }// TODO add your handling code here:
    }//GEN-LAST:event_jTextField7ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        if(jTextField7.getText()==null|| jTextField7.getText().length()==0){
            XDialog.alert("Chưa nhập số tiền khách hàng trả");
            return;
        }
        if(Long.parseLong(jTextField7.getText())<thanhToan){
            XDialog.alert("Khách Hàng Đưa Chưa Đủ Tiền");
            return;
        }
        this.pay();
// TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        lblFullname.setText(XAuth.user.getTenthat());
                ImageIcon originalIcon = new ImageIcon("src/main/java/icons/"+XAuth.user.getAvata());
        String imagePath="src/main/java/icons/"+XAuth.user.getAvata();
        BufferedImage image;
        this.Search();
        try {
            image = ImageIO.read(new File(imagePath));
            int width = image.getWidth();
            int height = image.getHeight();
            int w = width/(height/50);
            int h = height/(width/50);
        Image img = originalIcon.getImage();
        if(width>height){
            Image scaledImg = img.getScaledInstance(w, 50, Image.SCALE_SMOOTH);
            lblPhoto.setIcon(new ImageIcon(scaledImg));
        }else{
            Image scaledImg = img.getScaledInstance(50, h, Image.SCALE_SMOOTH);
            lblPhoto.setIcon(new ImageIcon(scaledImg));
        }} catch (IOException ex) {}
        this.fillCustomer();
//        fillToTable();
        this.Search();
        jScrollPane1.setSize(0,226);
        this.setWidth2();
        dai = jTextField1.getWidth();
//        System.out.println(dai+"");

        this.fillToTable();
// TODO add your handling code here:
    }//GEN-LAST:event_formWindowActivated

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        JDialogDonHoan dialog = new JDialogDonHoan(this, true);
        dialog.setVisible(true);
        int inputText = dialog.getInputText();
        String inputText2 = dialog.getInputText2();
        if (inputText != 0) {
            txtMadon.setText(inputText+"");
            txtNgayTao.setText(inputText2);
            
//            this.setEditable(true);
        this.setEditable(true);
//        this.create();
            fillToTable();// Cập nhật jLabel1
        }

    }//GEN-LAST:event_jButton14ActionPerformed

    private void jTextField1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField1MouseClicked
//        jScrollPane1.setVisible(true);
        jScrollPane1.setSize(dai,226);
        jPanel8.setSize(dai,226);
//        System.out.printf("1");// TODO add your handling code here:
    }//GEN-LAST:event_jTextField1MouseClicked

    private void formMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseClicked
        jScrollPane1.setSize(0,226);
        this.setWidth2();
//        jScrollPane1.setVisible(false);// TODO add your handling code here:
    }//GEN-LAST:event_formMouseClicked

    private void jPanel10MouseWheelMoved(java.awt.event.MouseWheelEvent evt) {//GEN-FIRST:event_jPanel10MouseWheelMoved
        jScrollPane1.setSize(0,226);
        this.setWidth2();
//        jScrollPane1.setVisible(false);// TODO add your handling code here:
    }//GEN-LAST:event_jPanel10MouseWheelMoved

    private void jPanel10MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel10MouseClicked
        jScrollPane1.setSize(0,226);
//this.setWidth2();
//        jScrollPane1.setVisible(false);// TODO add your handling code here:
    }//GEN-LAST:event_jPanel10MouseClicked

    private void jButton17ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton17ActionPerformed
        new JDialogQuanLySanPham((java.awt.Frame) getOwner(), true).setVisible(true);
// TODO add your handling code here:
    }//GEN-LAST:event_jButton17ActionPerformed

    private void jTextField1KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField1KeyTyped
        this.Search();
        
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1KeyTyped

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed
        this.setEditable(true);
        this.create();
        this.fillToTable();
        dathem();
        fillCustomer();
        Search();
jTextField7.setText("");
jTextField8.setText("");// TODO add your handling code here:
    }//GEN-LAST:event_jButton12ActionPerformed

    private void btnKhacHangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKhacHangActionPerformed
        new JDialogKhachHang((java.awt.Frame) getOwner(), true).setVisible(true);// TODO add your handling code here:
    }//GEN-LAST:event_btnKhacHangActionPerformed

    private void cboMaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cboMaItemStateChanged

        if(flag == true){
        flag = false;
        cboTen.setSelectedItem("");
        cboSDT.setSelectedItem("");
        cboMail.setSelectedItem("");
        flag = true;
        this.setCustomer(cboMa.getSelectedItem().toString());
    }
    }//GEN-LAST:event_cboMaItemStateChanged

    private void cboMaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cboMaMousePressed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboMaMousePressed

    private void cboTenItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cboTenItemStateChanged
        if(flag == true){
        flag = false;
        cboMa.setSelectedItem("");
        cboSDT.setSelectedItem("");
        cboMail.setSelectedItem("");
        flag = true;
        String a = cboTen.getSelectedItem().toString();
        if (a.contains(" - ")) {
            String[] numberPart = a.split(" - ");
            if (numberPart.length > 1) {
                this.setCustomer(numberPart[1]);// Trả về phần sau dấu " - "
            }
        }
    }
    }//GEN-LAST:event_cboTenItemStateChanged

    private void cboSDTItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cboSDTItemStateChanged
    if(flag == true){
        flag = false;
        cboTen.setSelectedItem("");
        cboMa.setSelectedItem("");
        cboMail.setSelectedItem("");
        flag = true;
        String a = cboSDT.getSelectedItem().toString();
        if (a.contains(" - ")) {
            String[] numberPart = a.split(" - ");
            if (numberPart.length > 1) {
                this.setCustomer(numberPart[1]);// Trả về phần sau dấu " - "
            }
        }
    }// TODO add your handling code here:
    }//GEN-LAST:event_cboSDTItemStateChanged

    private void cboMailItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cboMailItemStateChanged
    if(flag == true){
        flag = false;
        cboTen.setSelectedItem("");
        cboMa.setSelectedItem("");
        cboSDT.setSelectedItem("");
        flag = true;
        String a = cboMail.getSelectedItem().toString();
        if (a.contains(" - ")) {
            String[] numberPart = a.split(" - ");
            if (numberPart.length > 1) {
                this.setCustomer(numberPart[1]);// Trả về phần sau dấu " - "
            }
        }
    }    // TODO add your handling code here:
    }//GEN-LAST:event_cboMailItemStateChanged

    private void jPanel8MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel8MouseReleased
        jScrollPane1.setSize(dai,226);// TODO add your handling code here:
    }//GEN-LAST:event_jPanel8MouseReleased

    private void formComponentResized(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_formComponentResized
        lblFullname.setText(XAuth.user.getTenthat());
        this.fillCustomer();
        jScrollPane1.setSize(0,226);
        this.setWidth2();
        dai = jTextField1.getWidth();
//        System.out.println(dai+"");// TODO add your handling code here:
    }//GEN-LAST:event_formComponentResized

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        
        this.cancel();
        
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        this.setEditable(false);// TODO add your handling code here:
    }//GEN-LAST:event_formWindowOpened

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        
        this.postpone();
//        jTextField6.setText("");// TODO add your handling code here:
    }//GEN-LAST:event_jButton10ActionPerformed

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

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
                String tim = jComboBox1.getSelectedItem().toString();

        if(tim.equals("Giá")){
            cardLayout.show(jPanel2, "Gia");
//            System.out.println(tim);
        }else{
//            System.out.println(tim);
            cardLayout.show(jPanel2, "Ma");
        }
        jTextField1.setText("");
        txtThap.setText("0");
        txtCao.setText("0");
        Search();
//        this.fillToTable();// TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void txtThapMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtThapMouseClicked
        jScrollPane1.setSize(dai,226);
        jPanel8.setSize(dai,226);// TODO add your handling code here:
    }//GEN-LAST:event_txtThapMouseClicked

    private void txtCaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txtCaoMouseClicked
        jScrollPane1.setSize(dai,226);
        jPanel8.setSize(dai,226);// TODO add your handling code here:
    }//GEN-LAST:event_txtCaoMouseClicked

    private void jToggleButton1StateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jToggleButton1StateChanged
        jScrollPane1.setSize(0,226);
//        System.out.printf("0");
//        System.out.printf("1");// TODO add your handling code here:
    }//GEN-LAST:event_jToggleButton1StateChanged

    private void jLabel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseClicked
                pnlmenu.setSize(230,490);
        jScrollPane1.setSize(0,226);
        this.setWidth2();// TODO add your handling code here:
    }//GEN-LAST:event_jLabel11MouseClicked

    private void jComboBox1KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jComboBox1KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox1KeyPressed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        jScrollPane1.setSize(0,226);// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void cboMaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cboMaKeyTyped
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }// TODO add your handling code here:
    }//GEN-LAST:event_cboMaKeyTyped

    private void jTextField8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField8ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
//        Integer.parseInt(jTextField7.getText());
        if(jTextField7.getText()==null|| jTextField7.getText().length()==0){
            XDialog.alert("Chưa nhập số tiền");
            return;
        }
        try {
            float a = Long.parseLong(jTextField7.getText()) -(float)thanhToan;
        } catch (NumberFormatException e) {
            XDialog.alert("Số tiền đã nhập không hợp lệ");
            
        }
        float a = Long.parseLong(jTextField7.getText()) -(float)thanhToan;
        if(a>=0){
            
        jTextField8.setText(String.format("%,.1f", a));
        }else{
        XDialog.alert("Khách Hàng Đưa Chưa Đủ Tiền");
        }
        
//        thanhToan// TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTextField7KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jTextField7KeyTyped
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }// TODO add your handling code here:
    }//GEN-LAST:event_jTextField7KeyTyped
    HoaDonDAO daobill = new HoaDonDAOImpl();
    List<HoaDon> itemsbill = List.of();
    
    SanPhamDAO dao = new SanPhamDAOImpl() {};
    List<SanPham> items = List.of();
    
    ChiTietDAO daodetail = new ChiTietDAOImpl() {};
    List<HoaDonChiTiet> itemsdetail = List.of();
    
    KhachHangDAO daocus = new KhachHangDAOImpl();
    List<KhachHang> itemscus = List.of();
    
    boolean flagda;
    public void dathem() {
        numbers.clear();
        flagda=true;
        for (Component comp : jPanel10.getComponents()) {
            if (comp instanceof BillJPanel) {
                BillJPanel panel = (BillJPanel) comp;
                    
                    numbers.add(panel.getMa());
                    if(panel.getflag()==false){
                        flagda=false;
//                        jButton4.setEnabled(false);
                       
                    } 
            }
        }
        setEnabledpay();
//        System.out.println(numbers);
    }
    
    
    public void reupdate() {
        itemsdetail = daodetail.findAll();
        items = dao.findAll();
        itemsdetail.forEach(itemdetail -> {
            items.forEach(item -> {
                if(item.getMa()==itemdetail.getMamaytinh()){
                HoaDonChiTiet entity = new HoaDonChiTiet();
                float a2 =(100-item.getGiamgia());
                float b2 =(a2/100);
                float Gia2 = b2*(float) item.getGia();
                
                float b =100 - (int) itemdetail.getGiamgia();
                float a = (b/100);
                float q = Gia2 * (int) itemdetail.getSoluong() *a;
                entity.setMa(itemdetail.getMa());
                entity.setGia((double) q);
                daodetail.updategia(entity);
                }
            });
        });
    }
    
    public void Postpone() {
//        System.out.println("1");
//        txtMadon.setText("1");
    }
    
    public void updateSoLuong() {
        for (Component comp : jPanel10.getComponents()) {
            if (comp instanceof BillJPanel) {
                BillJPanel panel = (BillJPanel) comp;

                int soLuong = panel.getSoLuong();
                int Cosan = panel.getCosan();
                
                int Ma = panel.getMa();
                int Cuoi = Cosan - soLuong;
//                System.out.println(Cuoi);
                SanPham entity = new SanPham();
                entity.setCosan(Cuoi);
                entity.setMa(Ma);
                dao.update1(entity);
            }
        }
    }
        public void disable() {
        for (Component comp : jPanel10.getComponents()) {
            if (comp instanceof BillJPanel) {
                BillJPanel panel = (BillJPanel) comp;
                panel.disable();
            }
        }
    }
    
    public void setWidth() {
        jScrollPane1.setSize(dai,226);
    }
    public void setWidth2() {
        jButton1.doClick();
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
    
    public void SearchMa() {
        jPanel8.removeAll();
        items = dao.findAll();
        items.forEach(item -> {
            if((item.getMa()+"").contains(jTextField1.getText())){
                if(numbers.contains(item.getMa())){}else{
                    this.SearchNewJPanel(item.getTen(),item.getMa()+"",(float) item.getGia(),item.getGiamgia()+"",item.getGioihan()+"",item.getAnh(),item.getCosan()+"");
                }
            }
        jPanel8.revalidate();// Cập nhật layout
        jPanel8.repaint();
        });
    }
    
    public void SearchTen() {
        jPanel8.removeAll();
        items = dao.findAll();
        items.forEach(item -> {
            if((item.getTen()+"").contains(jTextField1.getText())){
                if(numbers.contains(item.getMa())){}else{
                    this.SearchNewJPanel(item.getTen(),item.getMa()+"",(float) item.getGia(),item.getGiamgia()+"",item.getGioihan()+"",item.getAnh(),item.getCosan()+"");
                }            
            }
        jPanel8.revalidate();// Cập nhật layout
        jPanel8.repaint();
        });
    }
double thap = 0 ;
double cao = 0 ;
    public void SearchGia() {
        
        thap = Float.parseFloat(txtThap.getText()) ;
        cao = Float.parseFloat(txtCao.getText()) ;
        
        jPanel8.removeAll();
        items = dao.findAll();
        items.forEach(item -> {
            float a =(100-item.getGiamgia());
            float b =(a/100);

            float GiaCuoi = b* (float) item.getGia();
            if(GiaCuoi>=thap && cao>=GiaCuoi){
                if(numbers.contains(item.getMa())){}else{
                    this.SearchNewJPanel(item.getTen(),item.getMa()+"",(float) item.getGia(),item.getGiamgia()+"",item.getGioihan()+"",item.getAnh(),item.getCosan()+"");
                }            
            }
        jPanel8.revalidate();// Cập nhật layout
        jPanel8.repaint();
        });
    }
    
    public void SearchNewJPanel(String Ten,String Ma,float Gia,String GiamGia,String GioiHan,String Anh,String Cosan) {
        SearchJPanel newPanel = new SearchJPanel();
        newPanel.setLabelText(Ten,Ma, Gia, GiamGia,GioiHan, Anh, Cosan);
        jPanel8.add(newPanel);
        jPanel8.revalidate();// Cập nhật layout
        jPanel8.repaint(); // Vẽ lại jPanel1
    }
    
    public void showNewJPanel(String Ten,String Ma,float Gia,String Gioihan,String Anh,String Cosan) {
        
        if(txtMadon.getText() == null || txtMadon.getText().isEmpty()){
            XDialog.alert("Hãy Tạo Hóa Đơn Mới");
            return;
        }
        if(txtMadon.isEnabled() == false){
            XDialog.alert("Hãy Tạo Hóa Đơn Mới");
            return;
        }
        BillJPanel newPanel = new BillJPanel();
        
        if(txtMadon.isEnabled()){
        this.createdetail(Ma,Gia);
        }
        this.fillToTable();
//        dathem();
        this.Search();
        jPanel10.revalidate();// Cập nhật layout
        jPanel10.repaint(); 
        jScrollPane1.setSize(0,226);
        jScrollPane1.setSize(dai,226);
        jPanel8.setSize(dai,226);
    }
    
    public HoaDonChiTiet setdetail(String Ma,double Gia) {
        HoaDonChiTiet entity = new HoaDonChiTiet();
        entity.setMahoadon(Integer.parseInt(txtMadon.getText()));
        entity.setMamaytinh(Integer.parseInt(Ma));
        entity.setGia(Gia);
        entity.setGiamgia(0);
        entity.setSoluong(1);
        return entity;
        
    }
    public void createdetail(String Ma,float Gia) {
        HoaDonChiTiet entity = this.setdetail(Ma,Gia);
        daodetail.create(entity);
//        dathem();
    }
    
    
    public void updatedetail(String Ma,Double Gia,String GiamGia,String SoLuong) {
        HoaDonChiTiet entity = new HoaDonChiTiet();
        entity.setMa(Integer.parseInt(Ma));
        entity.setGia(Gia);
        entity.setGiamgia(Integer.parseInt(GiamGia));
        entity.setSoluong(Integer.parseInt(SoLuong));
//        System.out.println("1");
        daodetail.update(entity);
//        this.fillToTable();
    }
    public void deletedetail(String Ma) {
        
        daodetail.deleteById(Long.parseLong(Ma));
//        numbers.remove("Ma");
//        System.out.println(Ma);
        this.fillToTable();
        dathem();
        this.Search();
        jPanel10.revalidate();// Cập nhật layout
        jPanel10.repaint();
    }
    public void fillToTable() {
        
        if(txtMadon.isEnabled()){
            jPanel10.removeAll();
        items = dao.findAll();
        itemsdetail = daodetail.findAll();
        items.forEach(item -> {
            itemsdetail.forEach(itemdetail -> {
                int k = 0;
                    if (txtMadon.getText() == null || txtMadon.getText().isEmpty()) {} else {
                        k = Integer.parseInt(txtMadon.getText());
                    }
                if(itemdetail.getMahoadon()==k){
                    if(itemdetail.getMamaytinh()==item.getMa()){
                        BillJPanel newPanel = new BillJPanel();
                            float a =(100-item.getGiamgia());
                            float b =(a/100);
                            float GiaCuoi = b*(float)item.getGia();
                            
                            newPanel.setLabelText(item.getTen(),item.getMa()+"", GiaCuoi, item.getAnh(),(int) item.getGioihan(),itemdetail.getSoluong(),(int) itemdetail.getGiamgia(),itemdetail.getMa()+"",item.getCosan());
                            jPanel10.add(newPanel);
                            jPanel10.revalidate();// Cập nhật layout
                            jPanel10.repaint(); 
                    }
                }
            });
        });
        this.updateGia();
        jScrollPane1.setSize(dai,226);
        this.setWidth();
        }
    }
int discount;
boolean flagdis;
    public void filldiscount() {
        discount = 0;
        float diem0 = (float) thanhToan/5000000;
        int diem = (int) Math.floor( diem0);
        
        itemsdetail = daodetail.findAll();
        itemsdetail.forEach(itemdetail -> {
            int k = 0;
            if (txtMadon.getText() == null || txtMadon.getText().isEmpty()) {} else {
                k = Integer.parseInt(txtMadon.getText());
            }
            if(itemdetail.getMahoadon() == k) {
                
                discount += itemdetail.getGiamgia();
            }
        });
//        textField.setForeground(Color.RED); 
        if(txtDht.getText() == null || txtDht.getText().length() == 0){
            jTextField6.setText("");
        }else{
//            System.out.println(txtDht.getText());
            int a = Integer.parseInt(txtDht.getText())-discount ;
            if(discount==0){
                jTextField6.setForeground(Color.BLACK); 
                jTextField6.setText(Integer.parseInt(txtDht.getText())+diem+"");
                flagdis=true;
            }else{
                if(a>=0){
                jTextField6.setForeground(Color.BLACK); 
                flagdis=true;
            }else{
                jTextField6.setForeground(Color.RED); 
                flagdis=false;
            }
            jTextField6.setText(a+"");
                
            }
            
        }
        setEnabledpay();
    }
    
    public void create() {
        daobill.deletetrangthai(0);
        jTextField12.setText("");
        HoaDon entity = this.setBill();
        daobill.create(entity);
        this.setfrombill();
//        this.fillToTable();
    }
    public HoaDon setBill() {
        HoaDon entity = new HoaDon();
        entity.setNguoiban(XAuth.user.getMa());
        LocalDateTime currentDateTime = LocalDateTime.now();
        Timestamp timestamp = Timestamp.valueOf(currentDateTime);
        entity.setNgaytao(timestamp);
        entity.setTrangthai(0);
        return entity;
    }
    public void setfrombill() {
        itemsbill = daobill.findAll();
        itemsbill.forEach(item -> {
            if(item.getTrangthai()==0){
                txtMadon.setText(item.getMa()+"");
                txtNgayTao.setText(item.getNgaytao()+"");
            }
        });
    }
    public String formatVND(double so) {
        return String.format("₫%,.1f", so);
    }
double thanhToan = 0;
    public void updateGia() {
        double tongTien = 0;
        double tongGiamGia = 0;

        for (Component comp : jPanel10.getComponents()) {
            if (comp instanceof BillJPanel) {
                BillJPanel panel = (BillJPanel) comp;

                double donGia = panel.getDonGia();
                int soLuong = panel.getSoLuong();
                int giamGia = panel.getGiamGia();

                double tien = donGia * soLuong;
                double giam = tien * (giamGia / 100.0);

                tongTien += tien;
                tongGiamGia += giam;
            }
        }

        thanhToan = tongTien - tongGiamGia;

        lblTongTien.setText(formatVND(tongTien));
        lblGiamGia.setText("-" + formatVND(tongGiamGia));
        lblTongThanhToan.setText(formatVND(thanhToan));
        
        lblTongThanhToan1.setText("<html>"+formatVND(tongTien)+" - "+formatVND(tongGiamGia)+" =<span style='font-size:35px;'><b><span style='color: red;'>"+formatVND(thanhToan)+"</b></span></span></html>");
        jScrollPane1.setSize(0,226);
        jScrollPane1.setSize(0,226);
        this.filldiscount();
        this.setWidth2();
    }
    public void fillCustomer() {
        flag = false;
        cboMa.removeAllItems();
        cboTen.removeAllItems();
        cboSDT.removeAllItems();
        cboMail.removeAllItems();
        AutoCompleteDecorator.decorate(cboMa);
        AutoCompleteDecorator.decorate(cboTen);
        AutoCompleteDecorator.decorate(cboSDT);
        AutoCompleteDecorator.decorate(cboMail);
        itemscus = daocus.findAll();
        itemscus.forEach(item -> {
            cboMa.addItem(item.getMa()+"");
            cboTen.addItem(item.getTenthat()+" - "+item.getMa());
            cboSDT.addItem(item.getSdt()+" - "+item.getMa());
            cboMail.addItem(item.getEmail()+" - "+item.getMa());
        });
//        System.out.printf("1");
        cboMa.setSelectedItem("");
        cboTen.setSelectedItem("");
        cboSDT.setSelectedItem("");
        cboMail.setSelectedItem("");
        txtDht.setText("");
        jTextField6.setText("");
        flag = true;
        this.settxtDht();
    }
    public void setCustomer(String a) {
        flag = false;
        for (int i = 0; i < cboMa.getItemCount(); i++) {
            String item = cboMa.getItemAt(i);
            if (a.equals(item)) {
                cboMa.setSelectedIndex(i);
                break;
            }
        }
        for (int i = 0; i < cboTen.getItemCount(); i++) {
            String item = cboTen.getItemAt(i);
            String numberPart = item.split(" - ")[1];
            if (a.equals(numberPart)) {
                cboTen.setSelectedIndex(i);
                break;
            }
        }
        for (int i = 0; i < cboSDT.getItemCount(); i++) {
            String item = cboSDT.getItemAt(i);
            String numberPart = item.split(" - ")[1];
            if (a.equals(numberPart)) {
                cboSDT.setSelectedIndex(i);
                break;
            }
        }
        for (int i = 0; i < cboMail.getItemCount(); i++) {
            String item = cboMail.getItemAt(i);
            String numberPart = item.split(" - ")[1];
            if (a.equals(numberPart)) {
                cboMail.setSelectedIndex(i);
                break;
            }
        }
        this.settxtDht();
        flag = true;
        this.filldiscount();
    }
    public void settxtDht() {
        try {
            Integer.parseInt(cboMa.getSelectedItem().toString());
        } catch (Exception e) {
            return;
        }
        txtDht.setText("");
        itemscus = daocus.findAll();
        cboMa.getSelectedItem().toString();
        if (cboMa.getSelectedItem().toString() == null || cboMa.getSelectedItem().toString().length() == 0) {
        } else {
        itemscus.forEach(item -> {
            if(item.getMa()==Integer.parseInt(cboMa.getSelectedItem().toString())){
                txtDht.setText(item.getDiem()+"");
            }
            
        });}
    }
    public void pay() {
        
        if ((cboMa.getSelectedItem().toString()) == null || (cboMa.getSelectedItem().toString()).length() == 0 ||(cboTen.getSelectedItem().toString()) == null || (cboTen.getSelectedItem().toString()).length() == 0) {
        JOptionPane.showMessageDialog(this, "Chưa Chọn Khách Hàng,hoặc khách hàng không hợp lệ");
        }else if(jPanel10.getComponentCount()==0){
            if (XDialog.confirm("Danh sách sản phẩm trống, bạn có chắc muốn thanh toán")) {
                pay1();
            }
        } else {
            pay1();
        }
    }
    public void pay1() {
        HoaDon entity = new HoaDon();
        entity.setNguoiban(XAuth.user.getMa());
        entity.setNguoimua(Integer.parseInt(cboMa.getSelectedItem().toString()));
        LocalDateTime currentDateTime = LocalDateTime.now();
        Timestamp timestamp = Timestamp.valueOf(currentDateTime);
        entity.setNgayban(timestamp);
        entity.setTrangthai(1);
        entity.setMa(Integer.parseInt(txtMadon.getText()));
        daobill.update(entity);
        jTextField12.setText(timestamp+"");
        this.updateSoLuong();
        disable();
        this.setEditable(false);
        KhachHang entityKhachHang = new KhachHang();
        entityKhachHang.setMa(Integer.parseInt(cboMa.getSelectedItem().toString()));
        if(cboMa.getSelectedItem().toString().equals("1")){
        entityKhachHang.setDiem(0);
        }else{
        entityKhachHang.setDiem(Integer.parseInt(jTextField6.getText()));
        }
        daocus.updateDiem(entityKhachHang);
        Search();
    }
    public void cancel() {
        int madon = Integer.parseInt(txtMadon.getText());
        HoaDon bill = daobill.findById((long)madon);

        if (bill != null) {
            if (bill.getTrangthai() == 1) {
                daobill.deleteById((long)madon);
            } else if (XDialog.confirm("Bạn muốn hủy đơn này?,\nDanh mục khách hàng của dơn sẽ trở thành khách lẻ")) {
                jScrollPane1.setSize(0,226);
                disable();
//                jPanel10.revalidate();
                this.setEditable(false);
                LocalDateTime currentDateTime = LocalDateTime.now();
                Timestamp timestamp = Timestamp.valueOf(currentDateTime);
                bill.setNgayban(timestamp);
                bill.setTrangthai(2);
                daobill.update2(bill);
//                this.setfrombill();

                lblTongTien.setText("₫0");
                lblGiamGia.setText("-₫0");
                lblTongThanhToan.setText("₫0");
                this.filldiscount();
                jTextField6.setText("");
                this.setWidth2();
                this.setWidth();
            }
        }
        

    }
    public void postpone() {
        int madon = Integer.parseInt(txtMadon.getText());
        HoaDon bill = daobill.findById((long)madon);

        if (bill != null) {
            if (bill.getTrangthai() == 1) {
                daobill.deleteById((long)madon);
            } else if (XDialog.confirm("Bạn muốn đặt trước đơn này?")) {
                this.setEditable(false);
                disable();
                LocalDateTime currentDateTime = LocalDateTime.now();
                Timestamp timestamp = Timestamp.valueOf(currentDateTime);
                bill.setNgayban(timestamp);
                bill.setTrangthai(3);
                daobill.update2(bill);
                this.setfrombill();


        lblTongTien.setText("₫0");
        lblGiamGia.setText("-₫0");
        lblTongThanhToan.setText("₫0");
        jTextField6.setText("");
        this.setWidth2();
        this.setWidth();
            }
        }
        
        
    }

    public void setEditable(boolean editable) {
        txtMadon.setEnabled(editable);
        txtNgayTao.setEnabled(editable);
        jTextField12.setEnabled(editable);
        jButton4.setEnabled(editable);
        jButton3.setEnabled(editable);
        jButton10.setEnabled(editable);
        jButton12.setEnabled(!editable);

    }
    
    public void setEnabledpay() {
        if(flagdis==true && flagda==true && jButton3.isEnabled()){
        jButton4.setEnabled(true);
        }else{
        jButton4.setEnabled(false);
        }
        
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
            java.util.logging.Logger.getLogger(JFRAMETrangChu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(JFRAMETrangChu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(JFRAMETrangChu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JFRAMETrangChu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new JFRAMETrangChu().setVisible(true);
            }
        });
    }
    public void Ten() {
        lblFullname.setText(XAuth.user.getTenthat());
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKhacHang;
    private javax.swing.JComboBox<String> cboMa;
    private javax.swing.JComboBox<String> cboMail;
    private javax.swing.JComboBox<String> cboSDT;
    private javax.swing.JComboBox<String> cboTen;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton17;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JLabel lblFullname;
    private javax.swing.JLabel lblFullname1;
    private javax.swing.JLabel lblGiamGia;
    private javax.swing.JLabel lblPhoto;
    private javax.swing.JLabel lblTongThanhToan;
    private javax.swing.JLabel lblTongThanhToan1;
    private javax.swing.JLabel lblTongTien;
    private javax.swing.JPanel pnlmenu;
    private javax.swing.JTextField txtCao;
    private javax.swing.JTextField txtDht;
    private javax.swing.JTextField txtMadon;
    private javax.swing.JTextField txtNgayTao;
    private javax.swing.JTextField txtThap;
    // End of variables declaration//GEN-END:variables
}
