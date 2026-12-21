
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

//public class FileHandling {
//
//	public static void main(String[] args) throws IOException {
//		File f = new File("C:\\cybersuccess\\info.txt");
//		
//		f.createNewFile();
//		
//		System.out.println("File created...");
//		
//		FileWriter writer = new FileWriter(f);
//		
//		writer.write("Welcome to file handling. File written on " + new java.util.Date());
//		
//		writer.close();
//		
//		System.out.println("File written...");
//		}
//
//}

//Sample code 2:
//public class FileHandling {
//	
//	public static void main(String[] args) throws IOException {
//		
//		File f = new File("C:\\CyberSuccess\\info.txt");
//		
//		FileReader reader = new FileReader(f);
//		
//		int ch = reader.read();
//		
//		while(ch != -1) {
//			System.out.print((char)ch);
//			ch = reader.read();
//		}
//	}
//	
//}


//Sample code 3:
public class FileHandling {
	
	public static void main(String[] args) throws IOException {
		
		File f = new File("C:\\");
		
		String[] a = f.list();
		
		for (String s : a)
			System.out.println(s);
	}
	
}
