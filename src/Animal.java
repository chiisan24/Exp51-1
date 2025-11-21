public class Animal {
	void speak() { System.out.println("..."); } 

}
class Dog extends Animal { 
	 @Override void speak() { System.out.println("ワン！"); } 
	 void run() { System.out.println("犬が走る！"); } 
	} 
	 
	class Cat extends Animal { 
	 @Override void speak() { System.out.println("ニャー！"); } 
	 void sleep() { System.out.println("猫が寝る..."); } 
	} 
	 
	class Bird extends Animal { 
	 @Override void speak() { System.out.println("チュン！"); } 
	 void fly() { System.out.println("鳥が飛ぶ！"); } 
	}