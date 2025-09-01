package com.subbu.questionmicro.entity;


public class Response {
	
	private Integer id;
	private String responses;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getResponses() {
		return responses;
	}
	public void setResponse(String responses) {
		this.responses = responses;
	}
	public Response(Integer id, String responses) {
		super();
		this.id = id;
		this.responses = responses;
	}

}
