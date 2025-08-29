package com.nt.crudOperation;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.nt.dao.AccDao;

public class AddDetail extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		double balance = Double.parseDouble(req.getParameter("balance"));
		String address = req.getParameter("address");
		Date dateOfCreation = Date.valueOf(req.getParameter("dateOfCreation"));
		String type = req.getParameter("type");
		double minbalance = Double.parseDouble(req.getParameter("minbalance"));
		boolean status = Boolean.parseBoolean(req.getParameter("status"));
		
		AccDao accdao=new AccDao();
		boolean added=accdao.addAccount(id,name,balance,address,dateOfCreation,type,minbalance,status);
		
		if(added) {
			
			
		}else {
			
		}
		
		
		

	}

}
