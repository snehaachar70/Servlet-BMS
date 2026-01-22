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

@WebServlet("/add-bike")
public class AddBikeServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res)
	        throws ServletException, IOException {

	    String model = req.getParameter("model");
	    String brand = req.getParameter("brand");
	    String color = req.getParameter("color");
	    String pricestr = req.getParameter("price");

	    int price = Integer.parseInt(pricestr);

	    Bike bike = new Bike();
	    bike.setModel(model);
	    bike.setBrand(brand);
	    bike.setColor(color);
	    bike.setPrice(price);

	    BikeRepository br = new BikeRepository();
	    br.saveBike(bike);

	    PrintWriter pw = res.getWriter();
	    pw.print("Bike Data saved successfully");
	}


}
