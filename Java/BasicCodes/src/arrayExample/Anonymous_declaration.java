package arrayExample;

public class Anonymous_declaration {

	public static void main(String[] args) {
		// Anonymous declaration
		info(new int[] { 11, 22, 33, 44, 55 });

	}

	public static void info(int arr[]) {
		System.out.println(arr[2]);
	}
}
