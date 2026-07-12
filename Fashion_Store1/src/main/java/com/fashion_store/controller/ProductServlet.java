package com.fashion_store.controller;

import com.fashion_store.dao.ProductDAO;
import com.fashion_store.dao.impl.ProductDAOImpl;
import com.fashion_store.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;


@WebServlet("/products")
public class ProductServlet extends HttpServlet {


    private ProductDAO productDAO = new ProductDAOImpl();


    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {


        String search = request.getParameter("search");

        String categoryParam = request.getParameter("category");

        String minParam = request.getParameter("minPrice");

        String maxParam = request.getParameter("maxPrice");

        String sort = request.getParameter("sort");



        int categoryId = 0;

        double minPrice = 0;

        double maxPrice = 9999999;



        try {


            // Category filter

            if(categoryParam != null && !categoryParam.isEmpty()) {

                categoryId = Integer.parseInt(categoryParam);

            }



            // Minimum price

            if(minParam != null && !minParam.isEmpty()) {

                minPrice = Double.parseDouble(minParam);

            }



            // Maximum price

            if(maxParam != null && !maxParam.isEmpty()) {

                maxPrice = Double.parseDouble(maxParam);

            }


        }
        catch(Exception e){

            e.printStackTrace();

        }



        // Default sorting

        if(sort == null || sort.isEmpty()) {

            sort = "latest";

        }



        /*
         * Get products based on:
         * search
         * category
         * price range
         * sorting
         */

        System.out.println("CATEGORY RECEIVED = " + categoryId);
        List<Product> products =
                productDAO.filterProducts(
                        search,
                        categoryId,
                        minPrice,
                        maxPrice,
                        sort
                );




        // Debug

        System.out.println("==============================");

        System.out.println("Search : " + search);

        System.out.println("Category ID : " + categoryId);

        System.out.println("Min Price : " + minPrice);

        System.out.println("Max Price : " + maxPrice);

        System.out.println("Sort : " + sort);

        System.out.println("Total Products : " + products.size());



        for(Product p : products){

            System.out.println(
                    p.getId()
                    + " | "
                    + p.getName()
                    + " | Category:"
                    + p.getCategoryId()
                    + " | Price:"
                    + p.getPrice()
            );

        }


        System.out.println("==============================");





        request.setAttribute(
                "products",
                products
        );


        request.setAttribute(
                "search",
                search
        );


        request.setAttribute(
                "category",
                categoryId
        );


        request.setAttribute(
                "minPrice",
                minParam
        );


        request.setAttribute(
                "maxPrice",
                maxParam
        );


        request.setAttribute(
                "sort",
                sort
        );




        request.getRequestDispatcher(
                "/WEB-INF/views/products.jsp"
        )
        .forward(request,response);

    }

}