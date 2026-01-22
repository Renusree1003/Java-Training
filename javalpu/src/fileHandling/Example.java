package fileHandling;
import java.io.*;
public class Example {
	public static void main(String[] args) throws IOException {
		
		File f=new File("C:FileHandling");  //create folder
		f.mkdir();
		System.out.println(f.getAbsolutePath());
//		File f1 = new File("myfile.txt");
//		f1.createNewFile();
		
		
//		//createing subfolder in different line
//		File f1 = new File(f,"Handling");
//		f1.mkdirs();
//		
//		//creating subfolder in same line
//		File f2 = new File("C:FileHandling\\Hello");
//		f2.mkdirs();
		
		//create file using file class
//		File f1 = new File(f,"Sample.java");
//		f1.createNewFile();
//		File f3 = new File(f, "Sample2.java");
//		f3.createNewFile();
//		System.out.println(f3.getAbsolutePath());
		
		
		
		
		
		//to print all the file names present in the folder.
		//we use listFiles() which returnns file type of array. 
//		File[] folder = f.listFiles();
//		if(folder!=null) {
//			for(File f4:folder) {
//				System.out.println(f4.getName());
//			}
//		}
		
		
		//file writer-------------
//		File f2 = new File(f,"Example.java");
//		f2.createNewFile();
//		
		File f3 = new File(f, "Example2.txt");
		f3.createNewFile();
//		FileWriter fw = new FileWriter(f3);
//		fw.write("Hello file handling");
//		fw.write("\n");
//		fw.write("byee guyssss");
//		fw.close();
		
		//buffered writer----------//use buffer writer for more efficiency
		BufferedWriter bw = new BufferedWriter(new FileWriter(f3));
		bw.write("marks == 90");
		bw.newLine();
		bw.write("name = renu");
		bw.close(); 
		
		//file reader---> to read the data from the file
//		FileReader fr = new FileReader(f3);
//		int read;
//		while((read = fr.read())!=-1) {   //-1 represents the end of the file
//			System.out.print((char)read);
//		}
//		fr.close();
		 
		
		//to read the data using bufferedReader
		BufferedReader br = new BufferedReader(new FileReader(f3));
		String reading;
		while((reading = br.readLine()) != null) {
			System.out.println(reading);
		}
		
		//to delete the file-----
		File f4 = new File(f,"exm.txt");
		f4.createNewFile();
		f4.delete();
		
		
		
		
		
		
		
		
				
	} 

}
