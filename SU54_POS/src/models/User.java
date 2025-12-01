/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Administrator
 */
public class User extends Action {

    private int id;
    private String userName;
    private String password;
    private String gender;
    private String urlImage;
    private String positionName;
    private static ArrayList<User> userlists = new ArrayList<>();
    public static String pathImage = "";
    DefaultTableModel mode = new DefaultTableModel();

    /**
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * @return the userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * @param userName the userName to set
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * @param password the password to set
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * @return the gender
     */
    public String getGender() {
        return gender;
    }

    /**
     * @param gender the gender to set
     */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /**
     * @return the positionName
     */
    public String getPositionName() {
        return positionName;
    }

    /**
     * @param positionName the positionName to set
     */
    public void setPositionName(String positionName) {
        this.positionName = positionName;
    }

    @Override
    public void create(JTable table) {
        this.userlists.add(this);
        this.getData(table);
        JOptionPane.showMessageDialog(null, "User created successfully!");
    }

    /**
     * @return the urlImage
     */
    public String getUrlImage() {
        return urlImage;
    }

    /**
     * @param urlImage the urlImage to set
     */
    public void setUrlImage(String urlImage) {
        this.urlImage = urlImage;
    }

    @Override
    public void getData(JTable table) {
        mode = (DefaultTableModel) table.getModel();
        mode.setRowCount(0);
        for (var item : userlists) {
            Object[] row = {item.id, item.userName, item.password, item.gender, item.positionName};
            mode.addRow(row);
        }
    }

    @Override
    public void deleteById(JTable table) {
        try {
            int selectedRow = table.getSelectedRow();
            this.id = Integer.valueOf(table.getValueAt(selectedRow, 0).toString());
            for (var item : userlists) {
                if (item.id == this.id) {
                    userlists.remove(item);
                    table.remove(item.id);
                    JOptionPane.showMessageDialog(null, "User deleted successfully!");
                    break;
                }
            }
        } catch(Exception ex){
            JOptionPane.showConfirmDialog(null, "Error:" + ex.getMessage());
        }
    }
