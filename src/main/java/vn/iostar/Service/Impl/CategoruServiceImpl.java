package vn.iostar.Service.Impl;

import java.util.List;

import vn.iostar.Service.ICategoryService;
import vn.iostar.dao.ICategoryDao;
import vn.iostar.dao.impl.CategoryDaoImpl;
import vn.iostar.model.CategoryModel;

public class CategoruServiceImpl implements ICategoryService{
	public ICategoryDao cateDao = new CategoryDaoImpl();
	
	@Override
	public List<CategoryModel> findALL() {
		return cateDao.findALL();
	}

	@Override
	public CategoryModel findById(int id) {
		return cateDao.findById(id);
	}

	@Override
	public void insert(CategoryModel category) {
		cateDao.insert(category);
	}

	@Override
	public void update(CategoryModel category) {
		CategoryModel cate = new CategoryModel();
		cate = cateDao.findById(category.getCategoryid());
		if (cate != null) {
			cateDao.update(category);
		}
	}

	@Override
	public void delete(int id) {
		CategoryModel cate = new CategoryModel();
		cate = cateDao.findById(id);
		if (cate != null) {
			cateDao.delete(id);
		}
	}

	@Override
	public List<CategoryModel> findByName(String keyword) {
		return cateDao.findByName(keyword);
	}

	@Override
	public List<CategoryModel> findByUserId(int userid) {
		return cateDao.findByUserId(userid);
	}


}
