package com.pojo3;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Courses {
	
	private List<WebAutomation> webAutomation;
	private List<Mobile> mobile;
	private List<Api> api;
	@JsonProperty("webAutomation")
	public List<WebAutomation> getWa() {
	    return webAutomation;
	}
	public void setWa(List<WebAutomation> webAutomation) {
	    this.webAutomation = webAutomation;
	}

	@JsonProperty("mobile")
	// Getter and Setter for 'mo' (Mobile)
	public List<Mobile> getMo() {
	    return mobile;
	}
	public void setMo(List<Mobile> mobile) {
	    this.mobile = mobile;
	}

	@JsonProperty("api")
	// Getter and Setter for 'api' (Api)
	public List<Api> getApi() {
	    return api;
	}
	public void setApi(List<Api> api) {
	    this.api = api;
	}
}
