package core.java.abstraction;

public class motors implements car{
@Override
public void acceralate() {
	System.out.println("can acceralate");
}
public static void main(String[] args) {
	motors s1 =new motors(); 
	s1.acceralate();
}
}
