package vn.iostar.controller;

import java.awt.print.Printable;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iostar.Service.ICategoryService;
import vn.iostar.Service.Impl.CategoruServiceImpl;
import vn.iostar.model.CategoryModel;
import vn.iostar.model.User;

@SuppressWarnings("serial")
@WebServlet(urlPatterns = "/waiting")
public class WaitingController extends HttpServlet {
	public ICategoryService cateService = new CategoruServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		if (session != null && session.getAttribute("account") != null) {
			User u = (User) session.getAttribute("account");
			req.setAttribute("username", u.getUserName() + "da thanh cong");
	        List<CategoryModel> listcate = cateService.findALL();
	        req.setAttribute("listcate", listcate);
	        if (u.getRoleid() != 0) {
	            req.getRequestDispatcher("/views/home.jsp").forward(req, resp);
	        }
			else {
				resp.sendRedirect(req.getContextPath() + "/home");
			}
		} else {
			resp.sendRedirect(req.getContextPath() + "/login");
		}
	 }
}