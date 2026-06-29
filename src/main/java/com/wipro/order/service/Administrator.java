package com.wipro.order.service;

import java.util.Date;
import java.util.List;

import com.wipro.order.bean.OrderBean;
import com.wipro.order.dao.OrderDAO;
import com.wipro.order.util.InvalidInputException;

public class Administrator {
	OrderDAO orderDao ;
	public String addRecord(OrderBean bean) throws InvalidInputException, ClassNotFoundException {
		orderDao = new OrderDAO();
		if(bean == null || bean.getCustomerName().isEmpty() || bean.getOrderDate() == null)
			 throw new InvalidInputException("INVALID INPUT");
		if( bean.getCustomerName().length()<2)
			 throw new InvalidInputException("INVALID CUSTOMER NAME");
		if( bean.getOrderItem().length()<2)
			 throw new InvalidInputException("INVALID ORDER ITEM");
		if(orderDao.recordExists(bean.getCustomerName(), new java.sql.Date(bean.getOrderDate().getTime())))
			throw new InvalidInputException("ALREADY EXISTS");
		String orderId = orderDao.generateOrderID(bean.getCustomerName(), new java.sql.Date(bean.getOrderDate().getTime()));
		bean.setOrderId(orderId);
		return orderDao.createRecord(bean);
	}
	public OrderBean viewRecord(String customerName, Date orderDate) throws ClassNotFoundException {
		orderDao = new OrderDAO();
		OrderBean orderBean = null;
		orderBean =orderDao.fetchRecord(customerName, new java.sql.Date(orderDate.getTime()));
		return orderBean;
	}
	public List<OrderBean> viewAllRecords(){
		orderDao = new OrderDAO();
		return orderDao.fetchAllRecords();
	}


}
