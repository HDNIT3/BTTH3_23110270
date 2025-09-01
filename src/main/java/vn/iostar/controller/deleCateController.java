package vn.iostar.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iostar.Service.ICategoryService;
import vn.iostar.Service.Impl.CategoruServiceImpl;

@WebServlet(urlPatterns = {"/admin/category/delete"})
public class deleCateController extends HttpServlet{
	private static final long serialVersionUID = 1L;
	
	ICategoryService cate = new CategoruServiceImpl();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id = req.getParameter("id");
		cate.delete(Integer.parseInt(id));
		resp.sendRedirect("/bai1/waiting");
	}
}
