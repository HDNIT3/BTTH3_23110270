package vn.iostar.Service;

import java.util.List;

import vn.iostar.model.CategoryModel;

public interface ICategoryService {
	List<CategoryModel> findALL();
	CategoryModel findById(int id);
	void insert(CategoryModel category);
	void update(CategoryModel category);
	void delete(int id);
	List<CategoryModel> findByName(String keyword);
	List<CategoryModel> findByUserId(int userid);
}
