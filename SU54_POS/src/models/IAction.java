/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package models;

import javax.swing.JTable;

/**
 *
 * @author Administrator
 */
public interface IAction {
    void create(JTable table);
    void updateById(JTable table);
    void deleteById(JTable table);
    void searchById(JTable table);
    void getData(JTable table);
}
