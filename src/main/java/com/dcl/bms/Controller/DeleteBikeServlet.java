package com.dcl.bms.Controller;

import java.io.IOException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

import com.dcl.bms.Repository.BikeRepository;


@WebServlet("/delete-bike")
public class DeleteBikeServlet  extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		int id = Integer.parseInt(req.getParameter("id"));

        BikeRepository br = new BikeRepository();
        br.deleteBike(id);

        res.setContentType("text/html");
        res.getWriter().println("<h3>Bike deleted successfully</h3>");
		
	}

}
