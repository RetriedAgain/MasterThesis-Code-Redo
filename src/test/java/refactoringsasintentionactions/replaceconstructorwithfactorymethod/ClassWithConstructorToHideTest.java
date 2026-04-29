package refactoringsasintentionactions.replaceconstructorwithfactorymethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClassWithConstructorToHideTest {

	ClassWithConstructorToHideTest() {
		System.out.println("Hello");
	}

	@Test
	void testClassWithConstructorToHide() {
		ClassWithConstructorToHide c = ClassWithConstructorToHide.createClassWithConstructorToHide(5, "Test", 3, 4);
		System.out.println(c);
		assertTrue(true);
	}

	@Test
	void classWithConstructorToHideTest() {
		ClassWithConstructorToHide c = ClassWithConstructorToHide.createClassWithConstructorToHide(5, "Test", 3, 4);
		System.out.println(c);
		assertTrue(true);
	}


}
