package refactoringsasintentionactions.replaceconstructorwithfactorymethod;

class ClassWithConstructorToHide {

	int a;
	String b;
	int c;
	int d;

	private ClassWithConstructorToHide(int a, String b, int... varArgC) {
		this.a = a;
		this.b = b;
		this.c = varArgC[0];
		this.d = varArgC[1];
	}

	static ClassWithConstructorToHide createClassWithConstructorToHide(int a, String b, int... varArgC) {
		return new ClassWithConstructorToHide(a, b, varArgC);
	}
}
