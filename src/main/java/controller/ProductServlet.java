/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.SanPhamDAO;
import dao.TheLoaiDAO;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/san-pham")
public class ProductServlet extends HttpServlet {

    /**
     *
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String maLoai = request.getParameter("maloai");

        TheLoaiDAO tlDAO = new TheLoaiDAO();
        SanPhamDAO spDAO = new SanPhamDAO();
        request.setAttribute("categories", tlDAO.getAll());
        if (maLoai == null) maLoai = "TL01";
        request.setAttribute("listProduct", spDAO.getByCategory(maLoai));
        request.setAttribute("currentCategory", tlDAO.getById(maLoai));

        request.getRequestDispatcher("category.jsp").forward(request, response);
    }
}