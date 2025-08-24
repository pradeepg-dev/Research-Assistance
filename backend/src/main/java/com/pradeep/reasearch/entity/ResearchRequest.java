package com.pradeep.reasearch.entity;

import lombok.Data;

@Data
public class ResearchRequest {
	private String content;

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getOperation() {
		return operation;
	}

	public void setOperation(String operation) {
		this.operation = operation;
	}

	private String operation;

}
