package com.blog_app.DAO;

import java.util.List;

import com.blog_app.model.Tags;

public interface TagDAO {

	void addTag(String tagname);
	
	void updateTagname(Tags tags);
	
	void deleteTagname(int tagid);
	
	Tags getTagname(int tagid);
	
	List<Tags> getallTagnames();
}
