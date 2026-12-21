package strings;

public class MutabilitySB {

	public static void main(String[] args) {

//		StringBuffer
//		StringBuffer sb = new StringBuffer("Namaste");
//		sb.append("Duniya");//same as concat() in String.
//		System.out.println(sb);
//		sb.reverse();
//		System.out.println(sb);

	
//		string bulider
//		StringBulider sb1 = new StringBuilder("YOLO");
//		sb1.append("- YOU ONLY LIVE ONCE");
//		sb1.reverse();
//		System.out.println(sb1);

		
//    String to StringBuffer/StringBuilder and vice versa		
	String str = "SBI YONO";
	StringBuffer sbi = new StringBuffer(str);
	sbi.deleteCharAt(5);
	System.out.println(sbi);
	sbi.delete(3,5 );
	System.out.println(sbi);
	
	String s = sbi.toString();
	System.out.println(s);
	
	}

}
