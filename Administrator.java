package com.wipro.delivery.service;

import java.util.Date;
import java.util.List;

import com.wipro.delivery.bean.DeliveryBean;
import com.wipro.delivery.dao.DeliveryDAO;
import com.wipro.delivery.util.InvalidInputException;

public class Administrator {
	DeliveryDAO dao=new DeliveryDAO();
	public String addRecord(DeliveryBean bean) throws InvalidInputException {
		if(bean==null || bean.getCustomerName()==null|| bean.getDeliveryPerson()==null) {
			throw new InvalidInputException();
		}
		if(bean.getCustomerName().length()<2) {
			return "INVALID CUSTOMER NAME";
		}
		if(bean.getDeliveryPerson().length()<2) {
			return "INVALID DELIVERY PERSON";
		}
		if(bean.getDeliveryItem().length()<2) {
			return "INVALID DELIVERY ITEM";
		}
		if(dao.recordExists(bean.getCustomerName(), bean.getDeliveryDate())) {
			return "ALREADY EXISTS";
		}
		String id=dao.generateDeliveryID(bean.getCustomerName(), bean.getDeliveryDate());
		bean.setDeliveryId(id);
		return dao.createRecord(bean);
	}
	
	public DeliveryBean viewRecord(String customerName, Date deliveryDate) {
		if(customerName==null || deliveryDate==null) {
			return null;
		}
		return dao.fetchRecord(customerName, deliveryDate);
	}
	
	public List<DeliveryBean> viewAllRecords(){
		return dao.fetchAllRecords();
	}

}
