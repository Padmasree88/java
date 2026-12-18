package sport;
abstract class pet{
	abstract void sound(); 
	void eat() {
		System.out.println("animal is eating");
	}
}
class zibra extends pet{
	@Override
	void sound() {
		System.out.println("zibra barks");
	}
}
class pig extends pet{
	@Override
	void sound() {
		System.out.println("pig manas");
	}
}
public class Demo8 {
public static void main(String[] args) {
	zibra a=new zibra();
	a.sound();
	pig c=new pig();
	c.sound();
}
}
