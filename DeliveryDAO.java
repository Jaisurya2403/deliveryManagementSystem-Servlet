package com.wipro.delivery.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.wipro.delivery.bean.DeliveryBean;
import com.wipro.delivery.util.DBUtil;

public class DeliveryDAO {
	Connection con=DBUtil.getConnection();
	public String createRecord(DeliveryBean bean) {
		int n=0;
		try {
			PreparedStatement ps=con.prepareStatement("insert into DELIVERY_TB values(?,?,?,?,?,?,?)");
			ps.setString(1, bean.getDeliveryId());
			ps.setString(2, bean.getDeliveryPerson());
			ps.setString(3, bean.getCustomerName());
			ps.setString(4,bean.getDeliveryItem());
			ps.setDate(5,new java.sql.Date(bean.getDeliveryDate().getTime()));
			ps.setString(6,bean.getStatus());
			ps.setString(7, bean.getRemarks());
			n=ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		if(n==1) {
			return bean.getDeliveryId();
		}
		return "FAIL";
	}
	public DeliveryBean fetchRecord(String customerName, Date deliveryDate) {
		DeliveryBean delivery=null;
		try {
			PreparedStatement ps=con.prepareStatement("select * from delivery_tb where customername=? and delivery_date=?");
			ps.setString(1, customerName);
			ps.setDate(2,new java.sql.Date(deliveryDate.getTime()));
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				delivery=new DeliveryBean();
				delivery.setDeliveryId(rs.getString(1));
				delivery.setDeliveryPerson(rs.getString(2));
				delivery.setCustomerName(rs.getString(3));
				delivery.setDeliveryItem(rs.getString(4));
				delivery.setDeliveryDate(rs.getDate(5));
				delivery.setStatus(rs.getString(6));
				delivery.setRemarks(rs.getString(7));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return delivery;
	}
	public String generateDeliveryID(String customerName, Date deliveryDate) {
		
		SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
			String temp = format.format(deliveryDate);
			temp+=customerName.substring(0,2).toUpperCase();
			try {
			PreparedStatement ps=con.prepareStatement("select delivery_seq.nextval from dual");
			ResultSet rs=ps.executeQuery();
			String seq="";
			if(rs.next()) {
				seq+=String.valueOf(rs.getInt(1));
			}
			temp+=seq;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return temp;
	}
	public boolean recordExists(String customerName, Date deliveryDate) {
		DeliveryBean bean=fetchRecord(customerName,deliveryDate);
		if(bean!=null) {
			return true;
		}
		return false;
	}
	public List<DeliveryBean> fetchAllRecords(){
		List<DeliveryBean> deliveryList=new ArrayList<>();
		try {
			PreparedStatement ps=con.prepareStatement("select * from delivery_tb");
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				DeliveryBean delivery=new DeliveryBean();
				delivery.setDeliveryId(rs.getString(1));
				delivery.setDeliveryPerson(rs.getString(2));
				delivery.setCustomerName(rs.getString(3));
				delivery.setDeliveryItem(rs.getString(4));
				delivery.setDeliveryDate(rs.getDate(5));
				delivery.setStatus(rs.getString(6));
				delivery.setRemarks(rs.getString(7));
				deliveryList.add(delivery);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return deliveryList;
		
	}

}
