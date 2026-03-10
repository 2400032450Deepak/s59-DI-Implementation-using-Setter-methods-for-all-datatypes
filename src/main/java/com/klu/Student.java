package com.klu;

import java.util.*;

public class Student 
{
	
	
	//primitive data
	int sid;
	String sname;
	String sgender;
	
	//wrapper class
	Integer sage;
	Float smarks;
	
	//Array data
	String[] fsubjects;
	
	//Collection Data
	List<String> sheronames;
	Set<String> sfriends;
	Map<String, Integer> semmarks;
	
	//non-primitive
	Course c1;
	
	public Student()
	{}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public String getSgender() {
		return sgender;
	}

	public void setSgender(String sgender) {
		this.sgender = sgender;
	}

	public Integer getSage() {
		return sage;
	}

	public void setSage(Integer sage) {
		this.sage = sage;
	}

	public Float getSmarks() {
		return smarks;
	}

	public void setSmarks(Float smarks) {
		this.smarks = smarks;
	}

	public String[] getFsubjects() {
		return fsubjects;
	}

	public void setFsubjects(String[] fsubjects) {
		this.fsubjects = fsubjects;
	}

	public List<String> getSheronames() {
		return sheronames;
	}

	public void setSheronames(List<String> sheronames) {
		this.sheronames = sheronames;
	}

	public Set<String> getSfriends() {
		return sfriends;
	}

	public void setSfriends(Set<String> sfriends) {
		this.sfriends = sfriends;
	}

	public Map<String, Integer> getSemmarks() {
		return semmarks;
	}

	public void setSemmarks(Map<String, Integer> semmarks) {
		this.semmarks = semmarks;
	}

	public Course getC1() {
		return c1;
	}

	public void setC1(Course c1) {
		this.c1 = c1;
	}
	
	public void display()
	{
		System.out.println("Student Details are: ");
		System.out.println("Id: "+sid);
		System.out.println("Name: "+sname);
		System.out.println("Gender: "+sgender);
		System.out.println("Age: "+sage);
		System.out.println("Marks: "+smarks);
		System.out.print("Favourite Subjects: ");
		
		for (String s1:fsubjects)
		{
			System.out.println(s1);
		}
		
		System.out.println("Student Favourite Heronames: "+sheronames);
		System.out.println("Student close friends are: "+sfriends);
		System.out.println("Student Sem wise Marks are: "+semmarks);
		System.out.println("Student Course Details are: ");
		System.out.println(c1.getCoursename()+"\t"+" Duration to complete is: "+ c1.getDuration()+" months");
	
	}
	
}
