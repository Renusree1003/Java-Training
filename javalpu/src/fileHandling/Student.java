package fileHandling;

import java.io.*;
public class Student implements Serializable{
	String name;
	int id;
	Student(String name, int id){
		this.name = name;
		this.id = id;
	}

}


