package replacetempwithquery;

import java.util.ArrayList;
import java.util.List;

class ClassWithTemp {

	private int nc;

	void methodWithTemp(int a, String b, int ... varargs) {

		System.out.println(usableTemp(a, b, varargs[0]));
	}

	private int usableTemp(long a, String b, int vararg) {
		return a + Integer.parseInt(b) + vararg + 5;
	}
}
