package constructorExample;

public class Books {
int id;
String name;
String author;
String publisher;
int price;


	public Books(int id, String name, String author, String publisher,int price) {
	this.id = id;
	this.name = name;
	this.author = author;
	this.publisher = publisher;
	this.price = price;
}
	void display()
	{
		System.out.println("ID: "+id);
		System.out.println("Name:"+name);
		System.out.println("Author:"+author);
		System.out.println("Publisher"+publisher);
		System.out.println("Price"+price);
		System.out.println("-----------------");
	}

	public static void main(String[] args) {
		Books b1 = new Books(1, "Java", "James Gosling", "Sun", 500);
        Books b2 = new Books(2, "Python", "Guido", "OReilly", 600);
        Books b3 = new Books(3, "C++", "Bjarne", "Pearson", 550);
        Books b4 = new Books(4, "C", "Dennis Ritchie", "PHI", 400);
        Books b5 = new Books(5, "HTML", "Tim Berners-Lee", "WebPub", 300);
        Books b6 = new Books(6, "CSS", "Hakon", "WebPub", 350);
        Books b7 = new Books(7, "JS", "Brendan Eich", "Netscape", 450);
        Books b8 = new Books(8, "DBMS", "Korth", "McGraw Hill", 700);
        Books b9 = new Books(9, "OS", "Galvin", "Wiley", 650);
        Books b10 = new Books(10, "CN", "Tanenbaum", "Pearson", 750);
	
	//display books
        b1.display();
        b2.display();
        b3.display();
        b4.display();
        b5.display();
        b6.display();
        b7.display();
        b8.display();
        b9.display();
        b10.display();
	}
}
