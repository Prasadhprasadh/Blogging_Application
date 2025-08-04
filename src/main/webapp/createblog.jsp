
<!DOCTYPE html>
<html>

<head>
	<title>Create blog page </title>
</head>

<body>
	
	<form action="create_blog">
		<label>Blog Name:</label><br>
		<input type="text" name="blogname" required><br>
		
		Content: <textarea rows="10" cols="50" name="content" required></textarea><br>
		
		Tags:   <input type="text" placeholder="Comma-separated" name="tags"><br>
		
		Category: <input type="text" name="category"><br>
		
		<input type="submit" value="Post Blog">
	</form>
</body>
</html>