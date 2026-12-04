
package com.restaurant.controller;

import java.io.IOException;
import java.util.List;

import com.restaurant.dao.FoodDAO;
import com.restaurant.model.Food;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class FoodServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private FoodDAO foodDAO;

    @Override
    public void init() throws ServletException {
        foodDAO = new FoodDAO();
        System.out.println("FOOD SERVLET INITIALIZED");
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        System.out.println("FOOD SERVLET IS RUNNING");

        try {
            List<Food> foodList = foodDAO.getAllFoodItems();

            request.setAttribute("foodList", foodList);

            request.getRequestDispatcher("/menu.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Unable to load food menu", e);
        }
    }
}
