package com.comparatorInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class SortId implements Comparator<Student> //to compare Student object
{
	
	@Override
	public int compare(Student o1, Student o2){
		Integer value1 = o1.getId();
		Integer value2 = o2.getId();
		
		if(value1>value2){
			return 1;
		}
		else if(value2 > value1){
			return -1;
		}
		else{
			return 0;
		}
	}
}


class SortHeight implements Comparator<Student> //to compare Student 
{
	@Override
	public int compare(Student o1, Student o2){
		Float value1 = o1.getHeight();
		Float value2 = o2.getHeight();
		
		if(value1>value2){
			return 1;
		}
		else if(value2 > value1){
			return -1;
		}
		else{
			return 0;
		}
	}
}	

class Student {
	private int id; 
	private String name;
	private float height;
	
	//Zero parameterized
	public Student(){
	
	}
	
	//Parameterized Constructor
	public Student(int id, String name, float height){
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
}

public class Main{
	public static void main(String[] args){
		
		SortId id = new SortId();
		SortHeight height = new SortHeight();
		
		Student s1 = new Student(2, "Mukesh", 5.11f);
		Student s2 = new Student(1, "Sukesh", 5.9f);
		
		ArrayList<Student> al = new ArrayList<>();
		al.add(s1);
		al.add(s2);
		System.out.println("Before sort: "+ al); //Before sorting
		Collections.sort(al, height); //passing al and height (SortHeight object)
		System.out.println("After sort: "+ al); //After Sorting
	}
}
