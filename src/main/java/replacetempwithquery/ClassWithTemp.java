package replacetempwithquery;

import java.util.ArrayList;
import java.util.List;

class ClassWithTemp {

	private int nc;

	void methodWithTemp(int a, String b, int ... varargs) {

		int usableTemp = (int) (55 + Math.random() + this.nc);

		System.out.println(usableTemp);
	}
}
