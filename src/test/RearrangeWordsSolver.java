package test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class RearrangeWordsSolver {
	
	
	public static String rearrangeWords(String s) {
		String[] s1=s.split(" ");
		s1[0]=s1[0].toLowerCase();
        List<String> list = Arrays.asList(s1);
        Collections.sort(list, (a, b) -> Integer.compare(a.length(), b.length()));
        String result = String.join(" ", list);
        return Character.toUpperCase(result.charAt(0)) + result.substring(1);


    }
	

	public static void main(String[] args) {
		String sentence = "Leetcode makes me happy";
		String res=rearrangeWords(sentence);
		System.out.println(res);
		
	}

}
