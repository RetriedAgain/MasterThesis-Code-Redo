package replacetempwithquery;

import java.util.ArrayList;
import java.util.List;

class ClassWithTemp {

	private int nc;

	void methodWithTemp(int a, String b, int ... varargs) {

		System.out.println(usableTemp(b, varargs, a));
	}

	private int usableTemp(String b, int[] varargs, int a) {
		return a + Integer.parseInt(b) + varargs[0] + 5;
	}
}
