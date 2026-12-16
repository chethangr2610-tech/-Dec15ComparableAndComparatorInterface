package com.UsingTreeSet;

import java.util.TreeSet;

class Student2 implements Comparable<Student2>{
	private int id; 
	private String name;
	private float height;
	
	//Zero parameterized
	public Student2(){
	
	}
	
	//Parameterized Constructor
	public Student2(int id, String name, float height){
		this.id = id;
		this.name = name;
		this.height = height;
	}
	
	//Setters
	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setHeight(float height) {
		this.height = height;
	}
	
	//Getters
	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public float getHeight() {
		return height;
	}
	
	@Override
	public String toString() {
		return id + " " + name + " " + height;
	}
	
	//Comparing based on ID
	@Override
	public int compareTo(Student2 o2){
		Student2 o1 = this;
		Integer val1 = o1.id;
		Integer val2 = o2.id;
		
		if(val1>val2){
			return 1;
		}
		else if(val2>val1){
			return -1;
		}
		else{
			return 0;
		}
	}
}

public class Main3{
	public static void main(String[] args){
		
		Student2 s1 = new Student2(2, "Mukesh", 5.11f);
		Student2 s2 = new Student2(1, "Sukesh", 5.9f);
		
		TreeSet<Student2> ts = new TreeSet<>();
		ts.add(s1);
		ts.add(s2);
		System.out.println(ts);
	}
}