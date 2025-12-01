package h3;

public class H3_main {

	public static boolean compareArraysVal(int[] a, int[] b) {

        if (a == null || b == null) return false;
        if (a.length != b.length) return false;
        
        int[] copyA = a.clone();
        int[] copyB = b.clone();
        
        java.util.Arrays.sort(copyA);
        java.util.Arrays.sort(copyB);
        
        for (int i = 0; i < copyA.length; i++) {
            if (copyA[i] != copyB[i]) {
                return false;
            }
        }

        return true;
    }
	
	public static void main(String[] args) {

        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};
        int[] f = {1, 1, 2};

        System.out.println(compareArraysVal(a, c));
        System.out.println(compareArraysVal(a, e));
        System.out.println(compareArraysVal(c, e));
        System.out.println(compareArraysVal(a, b));
        System.out.println(compareArraysVal(a, d));
        System.out.println(compareArraysVal(a, f));
        System.out.println(compareArraysVal(a, a));
    }
}
