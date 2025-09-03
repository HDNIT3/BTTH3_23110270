package vn.iostar.controller;

import java.io.File;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;
import vn.iostar.Service.ICategoryService;
import vn.iostar.Service.Impl.CategoruServiceImpl;
import vn.iostar.model.CategoryModel;
import vn.iostar.model.User;

@WebServlet(urlPatterns = { "/admin/category/add" })
@MultipartConfig(               
	    fileSizeThreshold = 1024 * 1024,     // 1MB cache
	    maxFileSize = 1024 * 1024 * 10,      // 10MB/file
	    maxRequestSize = 1024 * 1024 * 50    // 50MB/request
)
public class CategoryAddController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public ICategoryService cateService = new CategoruServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.getRequestDispatcher("/views/addcategory.jsp").forward(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		CategoryModel category = new CategoryModel();
		category.setCategoryname(req.getParameter("name"));
		category.setStatus(Integer.parseInt(req.getParameter("status")));
	
		// Lấy file upload
        Part filePart = req.getPart("images");
        String fileName = filePart.getSubmittedFileName();

        String uploadPath = "D:/upload";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) uploadDir.mkdirs();

     
        filePart.write(uploadPath + File.separator + fileName);

       
        category.setImages(fileName);
        HttpSession session = req.getSession();
		if (session != null && session.getAttribute("account") != null) {
			User u = (User) session.getAttribute("account");
			category.setUserid(u.getId());
		}
        
	
		cateService.insert(category);
		
		req.getRequestDispatcher("/views/home.jsp").forward(req,resp);
		
	}
}