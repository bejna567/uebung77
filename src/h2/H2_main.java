package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] r = change(new int[] {2,7,1,9}, new int[] {2,7,1,9}, 2, 4);
		System.out.println(Arrays.toString(r));
		
	}
	
	public static int[] change(int[] a, int[] b, int start, int end) {
		
		if (end <= start) {
			return new int[0];
		}
		
		
		boolean identisch = Arrays.compare(a,  b) == 0;
		
		if (!identisch) {
			
			return Arrays.copyOf(a,  a.length);
		} else {
			
			int[] copy = Arrays.copyOf(a,  a.length);
			Arrays.sort(copy);
			return Arrays.copyOfRange(copy,  start,  end);

		}
	}

}
