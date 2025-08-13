/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poly.cafe.util;

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

/**
 *
 * @author 6a3fs
 */
public class XImg {
    public static Image getAppIcon(){
        URL url = XImg.class.getResource("/poly/cafe/icon/trump-small.png");
        return new ImageIcon(url).getImage() ;
    }
}
