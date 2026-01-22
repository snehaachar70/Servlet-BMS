package com.dcl.bms.Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

import com.dcl.bms.Repository.BikeRepository;
import com.dcl.bms.model.Bike;

@WebServlet("/find-all")
public class FindAllBikeServlet extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {

		List<Bike> blList = BikeRepository.findAll();

		req.setAttribute("key", blList);
		RequestDispatcher rd = req.getRequestDispatcher("displayAll.jsp");
		rd.forward(req, res);
	}
}
