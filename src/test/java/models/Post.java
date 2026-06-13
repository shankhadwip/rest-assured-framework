package models;

public class Post {
	public int userId;
	public int id;
	public String title;
	public String body;
	
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public void setBody(String body) {
		this.body = body; 
	}
	   public int getUserId()    { return userId; }
	    public int getId()        { return id; }
	    public String getTitle()  { return title; }
	    public String getBody()   { return body; }
	 @Override
	 public String toString() {
		 return "Post{id= " + id +", userId= " + userId + ", title= '" + title + "', body='" + body +"'}";
	 }
}
