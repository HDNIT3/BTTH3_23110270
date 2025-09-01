package vn.iostar.controller;

import java.io.File;
import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import vn.iostar.Service.ICategoryService;
import vn.iostar.Service.Impl.CategoruServiceImpl;
import vn.iostar.model.CategoryModel;

@WebServlet(urlPatterns = {"/admin/category/edit" })
@MultipartConfig(               
	    fileSizeThreshold = 1024 * 1024,     // 1MB cache
	    maxFileSize = 1024 * 1024 * 10,      // 10MB/file
	    maxRequestSize = 1024 * 1024 * 50    // 50MB/request
)
public class CategoryEditController extends HttpServlet{
	
	private static final long serialVersionUID = 1L;
	
	public ICategoryService cateService = new CategoruServiceImpl();
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String id = req.getParameter("id");
		CategoryModel category = cateService.findById(Integer.parseInt(id));
		req.setAttribute("name",category.getCategoryname());
		req.setAttribute("status",category.getStatus());
		req.setAttribute("images",category.getImages());
		req.setAttribute("id",id);
		req.getRequestDispatcher("/views/editcategory.jsp").forward(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			
			String id = req.getParameter("id");
			CategoryModel category = cateService.findById(Integer.parseInt(id));
			category.setCategoryname(req.getParameter("name"));
			Part filePart = req.getPart("images");
			String fileName = (filePart != null && filePart.getSize() > 0) ? filePart.getSubmittedFileName() : "null";
			if (fileName!="null") {
				System.out.print("sss"+fileName);
		        String uploadPath = "D:/upload";
		        File uploadDir = new File(uploadPath);
		        if (!uploadDir.exists()) uploadDir.mkdirs();

		        filePart.write(uploadPath + File.separator + fileName);

		        category.setImages(fileName);
			}
			else {
				category.setImages(category.getImages());
			}
			
	        category.setStatus(Integer.parseInt(req.getParameter("status")));
		
			cateService.update(category);
				
			req.getRequestDispatcher("/views/home.jsp").forward(req,resp);
		} catch (Exception e) {
			System.out.print("|||||"+e.getMessage());
		}
		
	}
}
