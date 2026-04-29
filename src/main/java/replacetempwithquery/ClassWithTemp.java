package replacetempwithquery;

import java.util.ArrayList;
import java.util.List;

class ClassWithTemp {

	private int nc;

	void methodWithTemp(int a, String b, int ... varargs) {

		System.out.println(usableTemp(a, b, varargs));
	}

	private static int usableTemp(int a, String b, int[] varargs) {
		return a + Integer.parseInt(b) + varargs[0] + 5;
	}
}
