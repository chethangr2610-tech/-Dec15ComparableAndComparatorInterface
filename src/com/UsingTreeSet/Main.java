package com.UsingTreeSet;

import java.util.Comparator;
import java.util.Scanner;
import java.util.TreeSet;

class SortId implements Comparator<Student1> //to compare Student object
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


class SortHeight implements Comparator<Student1> //to compare Student 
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
		
		Scanner sc = new Scanner(System.in);
		
		SortId id = new SortId();
		SortHeight height = new SortHeight();
		
		TreeSet<Student1> ts = new TreeSet<>(id);
		
		System.out.println("Enter the no. of student: ");
		int n = sc.nextInt();
		
		for(int i = 1; i<=n; i++){
			System.out.println("Enter the id of Student "+i);
			int idd = sc.nextInt();
			
			sc.nextLine(); //To eat the extra new line character
			System.out.println("Enter the name of Student "+i);
			String name = sc.nextLine();
			
			System.out.println("Enter the height of Student "+i);
			float heightt = sc.nextFloat();
			
			ts.add(new Student1(idd, name, heightt));
		}	
		sc.close();
		
		System.out.println(ts);
	}
}
