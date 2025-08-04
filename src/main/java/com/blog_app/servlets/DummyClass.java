package com.blog_app.servlets;

import com.blog_app.DAO.BlogDAO;
import com.blog_app.DAO.CategoryDAO;
import com.blog_app.DAO.TagDAO;
import com.blog_app.DAO.UserDAO;
import com.blog_app.DAOImpl.BlogDAOImpl;
import com.blog_app.DAOImpl.CategoryDAOImpl;
import com.blog_app.DAOImpl.TagDAOImpl;
import com.blog_app.DAOImpl.UserDAOImpl;
import com.blog_app.model.User;

public class DummyClass {

	public static void main(String[] args) {
		
		CategoryDAO categoryDAOImpl = new CategoryDAOImpl();
		//categoryDAOImpl.addCategory("king");
		
		//Getdetailsbyid
//		Category category = categoryDAOImpl.getCategory(2);
//		System.out.println(category.toString());
//		System.out.println("got all details ");
		
		// Get all details
//		List<Category> all=categoryDAOImpl.getAllCategories();
//		all.forEach(x-> System.out.println(x.toString()));
		
		//Update
//		Category cat1=new Category("kingkk");
//		cat1.setCategoryid(2);
//		categoryDAOImpl.updateCategory(cat1);
////		
////		//Delete
//		categoryDAOImpl.deleteCategory(3);
//		System.out.println("\"kingkkk\"");
		
		
		TagDAO tagDAOImpl = new TagDAOImpl();
//		tagDAOImpl.addTag("economics");
//		tagDAOImpl.addTag("playing");
//		tagDAOImpl.addTag("youth");
//		
//		List<Tags> getallTagnames = tagDAOImpl.getallTagnames();
//		getallTagnames.forEach(x-> System.out.println(x.toString()));
		
//		System.out.println(tagDAOImpl.getTagname(2));
//		
//		Tags tag=new Tags("king");
//		tag.setTagid(4);
//		tagDAOImpl.updateTagname(tag);
//		
//		tagDAOImpl.deleteTagname(1);
		
		//Blog blog = new Blog("Technology", "Gen Ai models ", new Timestamp(System.currentTimeMillis()), new Timestamp(System.currentTimeMillis()), 8, 1);
		//blog.setBlogid(1);
		BlogDAO blogDAOImpl = new BlogDAOImpl();
		//blogDAOImpl.addBlog(blog);
		//blogDAOImpl.updateBlog(blog);
		
		
		//List<Blog> allBlogDetails = blogDAOImpl.getAllBlogDetails();
		//allBlogDetails.forEach(x-> System.out.println(x));
		
//		BlogTags blogtags=new BlogTags(4,2);
//		
//		BlogTagsDAO blogTagsDAOImpl = new BlogTagsDAOImpl();
//		//blogTagsDAOImpl.addblogtag(blogtags);
//		
//		List<BlogTags> getallblogtags = blogTagsDAOImpl.getallblogtags();
//		getallblogtags.forEach(x-> System.out.println(x));
//		
//		blogTagsDAOImpl.deleteblogtag(blogtags);
//		System.out.println(" *******************");
//		
//		List<BlogTags> getallblogtags1 = blogTagsDAOImpl.getallblogtags();
//		getallblogtags1.forEach(x-> System.out.println(x));
		
		
	//	User user=new User("kkkk", "king", "ring", "bang");
		UserDAO userDAOImpl = new UserDAOImpl();
		User userByEmailPassword = userDAOImpl.getUserByEmail("k@gmail.com");
		System.out.println(userByEmailPassword);
		
		
	}
}
