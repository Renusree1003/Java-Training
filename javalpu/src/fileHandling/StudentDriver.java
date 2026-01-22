package fileHandling;

import java.io.*;

public class StudentDriver{
	public static void main(String[] args) throws Exception{
		Student s = new Student("renu", 101);
		
		//to convert java object to byte 1st create a file
		FileOutputStream fs = new FileOutputStream("Hello5.txt");
		//pass the file ref for objectoutputStream 
		ObjectOutputStream os = new ObjectOutputStream(fs);
		//passing the student obj ref for ObjectOutputStream
		//inorder to get converted to byte code format
		os.writeObject(s);
		os.close();
		fs.close();
		
		//to convert byte to java object
		FileInputStream fis = new FileInputStream("Hello5.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Student ss = (Student)ois.readObject();
		System.out.println(ss.id);
		System.out.println(ss.name);
		
	}
}
