package com.wipro.delivery.servlets;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.wipro.delivery.bean.DeliveryBean;
import com.wipro.delivery.service.Administrator;
import com.wipro.delivery.util.InvalidInputException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	Administrator admin=new Administrator();
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action=request.getParameter("operation");
		if(action.equals("newRecord")) {
			String result=addRecord(request);
			if(result.equals("FAIL") || result.equals("INVALID CUSTOMER NAME") || result.equals("INVALID DELIVERY PERSON") || result.equals("INVALID DELIVERY ITEM") || result.equals("ALREADY EXISTS")) {
				RequestDispatcher rd=request.getRequestDispatcher("error.html");
				rd.forward(request,response);
			}
			else {
				RequestDispatcher rd=request.getRequestDispatcher("success.html");
				rd.forward(request,response);
			}
		}
		
		if(action.equals("viewRecord")) {
			DeliveryBean bean=viewRecord(request);
			if(bean==null) {
				RequestDispatcher rd=request.getRequestDispatcher("displayDelivery.jsp");
				rd.forward(request,response);
			}
			else {
				request.setAttribute("result",bean);
				RequestDispatcher rd=request.getRequestDispatcher("displayDelivery.jsp");
				rd.forward(request,response);
			}
		
		}
		
		if(action.equals("viewAllRecords")) {
			List<DeliveryBean> delivery=viewAllRecords(request);
			if(delivery==null) {
				RequestDispatcher rd=request.getRequestDispatcher("displayAllDeliveries.jsp");
				rd.forward(request,response);
			}
			else {
				request.setAttribute("result",delivery);
				RequestDispatcher rd=request.getRequestDispatcher("displayAllDeliveries.jsp");
				rd.forward(request,response);
			}
		
		
		}
		
		
	}
	
	public String addRecord(HttpServletRequest request) {
		DeliveryBean bean=new DeliveryBean();
		bean.setCustomerName(request.getParameter("customerName"));
		String date=String.valueOf(request.getParameter("deliveryDate"));
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date deliveryDate=null;
		try {
			deliveryDate = sdf.parse(date);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		bean.setDeliveryDate(deliveryDate);
		bean.setDeliveryItem(request.getParameter("deliveryItem"));
		bean.setDeliveryPerson(request.getParameter("deliveryPerson"));
		bean.setRemarks(request.getParameter("remarks"));
		bean.setStatus(request.getParameter("status"));
		String res=null;
		try {
			res=admin.addRecord(bean);
		} catch (InvalidInputException e) {
			e.printStackTrace();
			return "exception";
		}
		return res;
		
	}
	
	public DeliveryBean viewRecord(HttpServletRequest request) {
		String date=String.valueOf(request.getParameter("deliveryDate"));
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date deliveryDate=null;
		try {
			deliveryDate = sdf.parse(date);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return admin.viewRecord(request.getParameter("customerName"),deliveryDate );
		
	}
	
	public List<DeliveryBean> viewAllRecords(HttpServletRequest request){
		return admin.viewAllRecords();
		
	}

}
