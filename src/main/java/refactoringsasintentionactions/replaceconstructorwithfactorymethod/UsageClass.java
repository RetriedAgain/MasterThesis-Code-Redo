package refactoringsasintentionactions.replaceconstructorwithfactorymethod;

class UsageClass {
	public static void main(String[] args) {
		ClassWithConstructorToHide c = ClassWithConstructorToHide.createClassWithConstructorToHide(5, "Test", 3, 4);
		System.out.println(c);
	}
}
