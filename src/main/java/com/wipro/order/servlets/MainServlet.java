package com.wipro.order.servlets;

import java.io.IOException;
import java.util.List;

import com.wipro.order.bean.OrderBean;
import com.wipro.order.service.Administrator;
import com.wipro.order.util.InvalidInputException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	Administrator admin ;
	private static final long serialVersionUID = 1L;
	public String addRecord(HttpServletRequest request) throws ClassNotFoundException, InvalidInputException {
		OrderBean bean = new OrderBean();
		admin = new Administrator();
		bean.setCustomerName(request.getParameter("customerName"));
		bean.setOrderItem(request.getParameter("orderItem"));
		String OrderdateStr = request.getParameter("orderDate");
		java.sql.Date Orderdate = java.sql.Date.valueOf(OrderdateStr);
		bean.setOrderDate(Orderdate);
		String deliveryDateStr = request.getParameter("deliveryDate");
		java.sql.Date deliveryDate = java.sql.Date.valueOf(deliveryDateStr);
		bean.setDeliveryDate(deliveryDate);
		bean.setStatus(request.getParameter("status"));
		bean.setRemarks(request.getParameter("remarks"));
		return admin.addRecord(bean);
	}
	public OrderBean viewRecord(HttpServletRequest request) throws ClassNotFoundException {
		admin = new Administrator();
		String customerName =request.getParameter("customerName");
		String OrderdateStr = request.getParameter("orderDate");
		java.sql.Date Orderdate = java.sql.Date.valueOf(OrderdateStr);
		return admin.viewRecord(customerName, Orderdate);
	}
	public List<OrderBean>viewAllRecords(HttpServletRequest request){
		admin = new Administrator();
		return admin.viewAllRecords();
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation = request.getParameter("operation");
		if(operation.equals("newRecord")) {
			try {
				 String result = addRecord(request);
				 if(result.equals("FAIL")) {
						response.sendRedirect("error.html");
				 }
				 else response.sendRedirect("success.html");
			} catch (ClassNotFoundException | InvalidInputException e) {
					response.sendRedirect("error.html");
			}
		}
		else if(operation.equals("viewRecord")) {
			OrderBean bean = null;
			try {
				bean = viewRecord(request);
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			if(bean == null) {
				request.setAttribute("message", "No matching records exists! Please try again!");
				RequestDispatcher rd = request.getRequestDispatcher("displayOrder.jsp");
				rd.forward(request, response);
			}
			else {
				request.setAttribute("bean", bean);
				RequestDispatcher rd = request.getRequestDispatcher("displayOrder.jsp");
				rd.forward(request, response);
			}
		}
		else if(operation.equals("viewAllRecords")) {
			List<OrderBean> orderList = viewAllRecords(request);
			if(orderList.isEmpty()) {
				request.setAttribute("message", "No records Available!");
				RequestDispatcher rd = request.getRequestDispatcher("displayAllOrders.jsp");
				rd.forward(request, response);
			}
			else{
				request.setAttribute("orderList", orderList);
				RequestDispatcher rd = request.getRequestDispatcher("displayAllOrders.jsp");
				rd.forward(request, response);
			}
		}

	}

}
