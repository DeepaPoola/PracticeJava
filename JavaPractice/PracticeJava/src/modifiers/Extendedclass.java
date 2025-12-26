package modifiers;

  abstract class Abstractclass {
	  int a=10;
	abstract void add();

	void show() {
		System.out.println("hello");
	}
	

}

class Extendedclass extends Abstractclass{
public static void main(String[]args) {
	Extendedclass a=new Extendedclass();
	a.show();
	a.add();
	
}

@Override
void add() {
	// TODO Auto-generated method stub
	System.out.println("add");
}
}
