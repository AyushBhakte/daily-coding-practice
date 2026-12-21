package com.jdbc.model;

public class Teachers 
{
	private Integer id;
	private String tname;
	private String subject;
	private String feedback;
	
		public Teachers() {
		super();
		// TODO Auto-generated constructor stub
	}
		public Teachers(String tname, String subject, String feedback) {
			super();
			//this.id = id;
			this.tname = tname;
			this.subject = subject;
			this.feedback = feedback;
		}
		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getTname() {
			return tname;
		}

		public void setTname(String tname) {
			this.tname = tname;
		}

		public String getSubject() {
			return subject;
		}

		public void setSubject(String subject) {
			this.subject = subject;
		}

		public String getFeedback() {
			return feedback;
		}

		public void setFeedback(String feedback) {
			this.feedback = feedback;
		

	}
	
}
