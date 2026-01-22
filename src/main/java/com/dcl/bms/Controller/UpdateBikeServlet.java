package com.dcl.bms.Controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

import com.dcl.bms.Repository.BikeRepository;
import com.dcl.bms.model.Bike;

@WebServlet("/update-bike")
public class UpdateBikeServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		int id=Integer.parseInt(req.getParameter("id"));
		String model=req.getParameter("model");
		String brand=req.getParameter("brand");
		String color=req.getParameter("color");
		int price=Integer.parseInt(req.getParameter("price"));
		
		Bike bike=new Bike();
		bike.setId(id);
		bike.setModel(model);
		bike.setBrand(brand);
		bike.setColor(color);
		bike.setPrice(price);
		
		BikeRepository  br=new BikeRepository();
		br.updateBike(bike);
		
		res.setContentType("text/html");
		res.getWriter().println("<h3> Bike Updated Successfully</h3>");
		
		
	}

}
