package com.moudle3.tcomplex.controller;

import com.moudle3.tcomplex.model.RentalSpace;
import com.moudle3.tcomplex.service.RentalSpaceService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "RentalSpaceServlet", urlPatterns = "/rental-spaces")
public class RentalSpaceServlet extends HttpServlet {
    private final RentalSpaceService rentalSpaceService = new RentalSpaceService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String action = request.getParameter("action");
            if ("create".equals(action)) {
                showCreateForm(request, response);
            } else if ("delete".equals(action)) {
                showDeleteConfirm(request, response);
            } else {
                showList(request, response);
            }
        } catch (RuntimeException e) {
            handleError(request, response, e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String action = request.getParameter("action");
            if ("create".equals(action)) {
                createRentalSpace(request, response);
            } else if ("delete".equals(action)) {
                deleteRentalSpace(request, response);
            } else {
                response.sendRedirect(request.getContextPath() + "/rental-spaces");
            }
        } catch (RuntimeException e) {
            handleError(request, response, e);
        }
    }

    private void showList(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String officeType = request.getParameter("officeType");
        String maxPrice = request.getParameter("maxPrice");
        String floor = request.getParameter("floor");

        request.setAttribute("rentalSpaces", rentalSpaceService.findAll(officeType, maxPrice, floor));
        request.setAttribute("officeType", officeType);
        request.setAttribute("maxPrice", maxPrice);
        request.setAttribute("floor", floor);
        forward(request, response, "/view/rental-space/list.jsp");
    }

    private void showCreateForm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("rentalSpace", new RentalSpace());
        forward(request, response, "/view/rental-space/create.jsp");
    }

    private void createRentalSpace(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RentalSpace rentalSpace = rentalSpaceService.buildRentalSpace(
                request.getParameter("code"),
                request.getParameter("area"),
                request.getParameter("status"),
                request.getParameter("floor"),
                request.getParameter("officeType"),
                request.getParameter("description"),
                request.getParameter("rentPrice"),
                request.getParameter("startDate"),
                request.getParameter("endDate")
        );

        List<String> errors = rentalSpaceService.create(rentalSpace);
        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.setAttribute("rentalSpace", rentalSpace);
            forward(request, response, "/view/rental-space/create.jsp");
            return;
        }
        response.sendRedirect(request.getContextPath() + "/rental-spaces");
    }

    private void showDeleteConfirm(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String code = request.getParameter("code");
        request.setAttribute("rentalSpace", rentalSpaceService.findByCode(code));
        forward(request, response, "/view/rental-space/delete.jsp");
    }

    private void deleteRentalSpace(HttpServletRequest request, HttpServletResponse response) throws IOException {
        rentalSpaceService.deleteByCode(request.getParameter("code"));
        response.sendRedirect(request.getContextPath() + "/rental-spaces");
    }

    private void forward(HttpServletRequest request, HttpServletResponse response, String path) throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher(path);
        dispatcher.forward(request, response);
    }

    private void handleError(HttpServletRequest request, HttpServletResponse response, RuntimeException e) throws ServletException, IOException {
        request.setAttribute("errorMessage", e.getMessage());
        forward(request, response, "/view/error.jsp");
    }
}
