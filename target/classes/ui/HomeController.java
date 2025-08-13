package ui;

import javax.swing.JDialog;
import javax.swing.JFrame;
import ui.manager.BillManagerJDialog;
import ui.manager.CategoryManagerDialog;
import ui.manager.ComputerManagerJDialog;
//import poly.cafe.ui.manager.RevenueManagerJDialog;
import ui.manager.UserManagerDialog;
import util.XDialog;

public interface HomeController {
    /**
     * Hiển thị cửa sổ chào
     * Hiển thị cửa sổ đăng nhập
     * Hiển thị thông tin user đăng nhập
     * Disable/Enable các thành phần tùy thuộc vào vai trò đăng nhập
     */
    void init();
    
    default void exit(){
        if(XDialog.confirm("Bạn muốn kết thúc?")){
            System.exit(0);
        }
    }
    default void showJDialog(JDialog dialog){
        dialog.setLocationRelativeTo(null);
        dialog.setVisible(true);
    }
    default void showWelcomeJDialog(JFrame frame){
        this.showJDialog(new WellcomeJDialog(frame, true));
    }
    default void showLoginJDialog(JFrame frame){
        this.showJDialog(new LoginJDialog(frame, true));
    }
    default void showChangePasswordJDialog(JFrame frame){
        this.showJDialog(new AccountJDialog(frame, true));
    }
    default void showDrinkManagerJDialog(JFrame frame){
        this.showJDialog(new ComputerManagerJDialog(frame, true));
    }
    default void showCategoryManagerJDialog(JFrame frame){
        this.showJDialog(new CategoryManagerDialog(frame, true));
    }
    default void showCardManagerJDialog(JFrame frame){
//        this.showJDialog(new CardManagerJDialog(frame, true));
    }
    default void showBillManagerJDialog(JFrame frame){
        this.showJDialog(new BillManagerJDialog(frame, true));
    }
    default void showUserManagerJDialog(JFrame frame){
        this.showJDialog(new UserManagerDialog(frame, true));
    }
    default void showSalesJDialog(JFrame frame){
//        this.showJDialog(new SalesJDialog(frame, true));
    }
    default void showHistoryJDialog(JFrame frame){
        this.showJDialog(new HistoryJDialog(frame, true));
    }
    default void showRevenueManagerJDialog(JFrame frame){
//        this.showJDialog(new RevenueManagerJDialog(frame, true));
    }
}