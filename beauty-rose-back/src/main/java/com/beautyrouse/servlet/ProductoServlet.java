/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.beautyrouse.servlet;

import com.beautyrouse.dao.ProductoDAO;
import com.beautyrouse.model.Categoria;
import com.beautyrouse.model.Producto;
import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author Usuario
 */
@WebServlet("/api/productos")
public class ProductoServlet extends HttpServlet {

    ProductoDAO productoDAO = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String categoria = request.getParameter("categoria");

        List<Producto> productos;

        if (categoria != null) {
            productos = productoDAO.listarPorCategoria(Long.parseLong(categoria));

        } else {
            productos = productoDAO.listar();
        }

        String json = new Gson().toJson(productos);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
    }

}
