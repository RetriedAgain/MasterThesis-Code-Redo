package replacetempwithquery;

import java.util.ArrayList;
import java.util.List;

class ClassWithTemp {

	private int nc;

	void methodWithTemp(int a, String b, int ... varargs) {

		System.out.println(secret(varargs[0], nc, b, a));
	}

	public static int secret(int secret2, int secret3, String secret4, int secret5) {
		return secret5 + Integer.parseInt(secret4) + secret2 + 5 + secret3;
	}
}
