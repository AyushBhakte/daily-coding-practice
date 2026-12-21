package com.NestedClassExample;

public  class Astrology {
	String issue1 = "neend nahi aati!";
	static String issue2 = "bechani sa lagta hai!";
	private String issue3 = "kaam me man nahi lagta!";
	void issues()
	{
		class Panditji
		{
			public void upay()
			{
				System.out.println(issue1);
				System.out.println(issue2);
				System.out.println(issue3);
			
				System.out.println("AAP BAHUT PARESHAN LAG RAHE HO!");
				System.out.println("AAPKO LOVEIYA KA BIMARI HAI");
				System.out.println("UPAY - ROZ SUBHA ULTE PAW DODNA HONGA");
				System.out.println("UPAY - SUBHA UTHO");
			}
		}
		Panditji p = new Panditji();
		p.upay();	
	}
	public void issue()
		{
			
		}
	public static void main(String[] args) 
	{
		Astrology astro = new Astrology();
		astro.issues();
	}
}
