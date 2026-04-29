package replacetempwithquery;

import java.util.ArrayList;
import java.util.List;

class ClassWithTemp {

	private int nc;

	void methodWithTemp(int a, String b, int ... varargs) {

		System.out.println(usableTemp(a, b, varargs));
	}

	private int usableTemp(int secret1, String secret2, int[] secret3) {
		return secret1 + Integer.parseInt(secret2) + secret3[0] + 5;
	}
}
