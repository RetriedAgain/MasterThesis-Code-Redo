package replacetempwithquery;

import java.util.ArrayList;
import java.util.List;

class ClassWithTemp {

	private int nc;

	void methodWithTemp(int a, String b, int ... varargs) {

		int usableTemp = a + Integer.parseInt(b) + varargs[0] + 5 + this.nc;

		System.out.println(usableTemp);
	}
}
