package strings;

public class Split {

	public static void main(String[] args) {
		/*
		String fruit = "Watermelon";
		String s[]=fruit.split("e");
		System.out.println(s[3]);
		*/
		
		int and=0,an=0;
		String sentence = "An Elephant and an ant are friends.";
		String words[] = sentence.split(" ");
		for(int i =0;i<words.length;i++)
		{
			if(words[i].equalsIgnoreCase("and"))
			{
				and++;
			}
			if(words[i].equalsIgnoreCase("an"))
			{
				an++;
			}
		}
		System.out.println("And "+and);
		System.out.println("An "+an);
	}
	}
		
//String s = "DUNIYA";
