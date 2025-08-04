package com.blog_app.DAO;

import java.util.List;

import com.blog_app.model.BlogTags;

public interface BlogTagsDAO {
	
	void addblogtag(BlogTags blogtags);
	
	//void updateblogtag(BlogTags blogtags);
	
	void deleteblogtag(BlogTags blogtags);
	
	BlogTags getblogtag(BlogTags blogtags);
	
	List<BlogTags> getallblogtags();
}
