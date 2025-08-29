package com.nt.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

import com.nt.connectionfactory.ConnectionFactory;

public class AccDao {
	
	public boolean addAccount(int id,String name,double balance,String address,Date dateOfCreation,String type,double minbalance,boolean status) {
		
		try {
			Connection con=ConnectionFactory.getCon();
			PreparedStatement ps=con.prepareStatement(
					"INSERT INTO account(id,name,balance,address,dateOfCreation,type,minbalance,status)");
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setDouble(3, balance);
			ps.setString(4, address);
			ps.setDate(4, dateOfCreation);
			ps.setString(5, type);
			ps.setDouble(6, minbalance);
			ps.setBoolean(8, status);
			int result=ps.executeUpdate();
			
			return true;
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		return false;
		
	}
	
//----------------------------------------deleteAccountDetail--------------------------------------//
	public void deleteAcc() {
		Connection con=ConnectionFactory.getCon();
		PreparedStatement ps=null;
		try {
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	
	}

}
