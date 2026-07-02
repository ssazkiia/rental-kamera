package pbo1_p6_tugasindividu;

import java.util.Arrays;

public class StringBufferDemo {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();
        sb.append(new Integer(2));
        sb.append("; ");
        sb.append(false);
        sb.append("; ");
        sb.append(Arrays.asList(1, 2, 3));
        sb.append("; ");
        System.out.println(sb); // Output: 2; false; [1, 2, 3];
    }
}
