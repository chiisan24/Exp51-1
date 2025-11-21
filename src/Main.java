import java.util.List;

public class Main {

	public static void main(String[] args) {
		 List<Animal> zoo = List.of(new Dog(), new Cat(), new Bird()); 
		
		 for (Animal a : zoo) { 
		 a.speak(); // 共通動作（ポリモーフィズム） 
		 
		 // ここに「実体ごとの追加動作」を書く（この演習の本題） 
			 if(a  instanceof Dog) {
				 Dog d = (Dog) a;
				 d.run();
			 }else {
				 System.out.println("");
			 }
			 if(a  instanceof Cat) {
				 Cat d = (Cat) a;
				 d.sleep();
			 }else {
				 System.out.println("aaaaaaa");
			 }
			 if(a  instanceof Bird) {
				 Bird d = (Bird) a;
				 d.fly();
			 }else {
				 System.out.println("m");
			 }
		 } 
	}

}
