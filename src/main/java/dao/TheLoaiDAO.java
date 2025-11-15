/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import context.DbContext;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.TheLoai;
import java.sql.*;
/**
 *
 * @author ADMIN
 */
public class TheLoaiDAO {
    public List<TheLoai> getAll() {
        List<TheLoai> list = new ArrayList<>();
        String sql = "SELECT * FROM TheLoai";
        try (Connection con = new DbContext().getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new TheLoai(rs.getString("MaLoai"), rs.getString("TenLoai")));
            }
        } catch (SQLException e) {
        }
        return list;
    }
    public TheLoai getById(String id) {
        String sql = "SELECT * FROM TheLoai WHERE MaLoai=?";
        try (Connection con = new DbContext().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new TheLoai(rs.getString("MaLoai"), rs.getString("TenLoai"));
            }
        } catch (SQLException e) {
        }
        return null;
    }
}

