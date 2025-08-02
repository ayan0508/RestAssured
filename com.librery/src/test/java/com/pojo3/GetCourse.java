package com.pojo3;

public class GetCourse {
	private String url;
    private String services;
    private String expertise;
    private Courses Courses;
    private String instructor;
    private String linkedIn;
    
	public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }

    // Getter and Setter for 'services'
    public String getServices() {
        return services;
    }
    public void setServices(String services) {
        this.services = services;
    }

    // Getter and Setter for 'expertise'
    public String getExpertise() {
        return expertise;
    }
    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    // Getter and Setter for 'Courses' (Assumed it's a class-type member)
    public Courses getCourses() {
        return Courses;
    }
    public void setCourses(Courses Courses) {
        this.Courses = Courses;
    }

    // Getter and Setter for 'instructor'
    public String getInstructor() {
        return instructor;
    }
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    // Getter and Setter for 'linkedIn'
    public String getLinkedIn() {
        return linkedIn;
    }
    public void setLinkedIn(String linkedIn) {
        this.linkedIn = linkedIn;
    }
}
