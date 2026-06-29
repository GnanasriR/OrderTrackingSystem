package com.wipro.order.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.order.bean.OrderBean;
import com.wipro.order.util.DBUtil;

public class OrderDAO {
	private Connection con;
	private PreparedStatement ps;
	private ResultSet rs;
	public String createRecord(OrderBean bean) {
		try {
			con = DBUtil.getDBConnection();
			ps = con.prepareStatement("INSERT INTO ORDER_TB VALUES (?,?,?,?,?,?,?)");
			ps.setString(1, bean.getOrderId());
			ps.setString(2, bean.getCustomerName());
			ps.setString(3, bean.getOrderItem());
			ps.setDate(4, new java.sql.Date(bean.getOrderDate().getTime()));
			ps.setDate(5, new java.sql.Date(bean.getDeliveryDate().getTime()));
			ps.setString(6, bean.getStatus());
			ps.setString(7, bean.getRemarks());
			if(ps.executeUpdate()>0)
				return bean.getOrderId();
		}catch( SQLException e) {
			System.out.println(e);
		}
		return "FAIL";
	}
	public OrderBean fetchRecord(String customerName, Date orderDate) throws ClassNotFoundException {
		OrderBean bean = null;
		try{
		con = DBUtil.getDBConnection();
		ps = con.prepareStatement("SELECT * FROM ORDER_TB WHERE CUSTOMERNAME = ? AND ORDER_DATE = ? ");
		ps.setString(1, customerName);
		ps.setDate(2, orderDate);
		rs = ps.executeQuery();
		while(rs.next()) {
			bean = new OrderBean();
			bean.setOrderId(rs.getString(1));
			bean.setCustomerName(customerName);
			bean.setOrderItem(rs.getString(3));
			bean.setOrderDate(rs.getDate(4));
			bean.setDeliveryDate(rs.getDate(5));
			bean.setStatus(rs.getString(6));
			bean.setRemarks(rs.getString(7));
		}
	}catch(SQLException e) {
		System.out.println(e);
	}
		return bean;
	}
	public String generateOrderID(String customerName, Date orderDate) throws ClassNotFoundException {
		DateFormat f = new SimpleDateFormat("yyyyMMdd");
		String temp = f.format(orderDate);
		int seq = 0;
		try {
			con = DBUtil.getDBConnection();
			ps = con.prepareStatement("SELECT ORDER_SEQ.NEXTVAL FROM DUAL");
			rs = ps.executeQuery();
			if(rs.next()) {
				seq = rs.getInt(1);
			}
		}catch(SQLException e) {
			System.out.println(e);
		}
		String seq_str = String.format("%02d", seq);
		return temp + customerName.substring(0,2).toUpperCase() + seq_str;
	}
	public boolean recordExists(String customerName, Date orderDate) throws ClassNotFoundException {
		OrderBean bean = fetchRecord(customerName , orderDate);
		if(bean != null) return true;
		return false;
	}
	public List<OrderBean> fetchAllRecords(){
		List<OrderBean> orders = new ArrayList<>();
		try {
			con = DBUtil.getDBConnection();
			ps = con.prepareStatement("SELECT * FROM ORDER_TB");
			rs = ps.executeQuery();
			while(rs.next()) {
				OrderBean orderBean = new OrderBean();
				orderBean.setOrderId(rs.getString(1));
				orderBean.setCustomerName(rs.getString(2));
				orderBean.setOrderItem(rs.getString(3));
				orderBean.setOrderDate(rs.getDate(4));
				orderBean.setDeliveryDate(rs.getDate(5));
				orderBean.setStatus(rs.getString(6));
				orderBean.setRemarks(rs.getString(7));
				orders.add(orderBean);
			}
			}catch(SQLException e) {
				System.out.println(e);
		}
		return orders;
	}
	
}
