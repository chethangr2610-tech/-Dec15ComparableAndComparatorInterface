package com.UsingTreeSet;

import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

class SortId1 implements Comparator<Student1> //to compare Student object
{
	
	//This method has the information to sort tree set based on id
	@Override
	public int compare(Student1 o1, Student1 o2){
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


class SortHeight1 implements Comparator<Student1> //to compare Student 
{
	@Override
	public int compare(Student1 o1, Student1 o2){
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


class Student1 {
	private int id; 
	private String name;
	private float height;
	
	//Zero parameterized
	public Student1(){
	
	}
	
	//Parameterized Constructor
	public Student1(int id, String name, float height){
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

public class Main2{
	public static void main(String[] args){
		
		SortId1 id = new SortId1();
		SortHeight1 height = new SortHeight1();
		
		Student1 s1 = new Student1(2, "Mukesh", 5.11f);
		Student1 s2 = new Student1(1, "Sukesh", 5.9f);
		
		TreeSet<Student1> ts = new TreeSet<>(id);//It'll sort based on id
		ts.add(s1);
		ts.add(s2);
		System.out.println(ts);
	}
}