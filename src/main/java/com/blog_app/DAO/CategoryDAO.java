package com.blog_app.DAO;

import java.util.List;

import com.blog_app.model.Category;

public interface CategoryDAO {

	void addCategory(String category);
	
	Category getCategory(int cid);
	
	Category getCategoryIdByName(String name);
	
	List<Category> getAllCategories();
	
	void updateCategory(Category category);
	
	void deleteCategory(int cid);
}
