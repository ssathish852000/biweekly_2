package test;

public class MinFrogsSolver {
	
	public static int  minNumberOfFrogs(String croakOfFrogs) {
        int c = 0, r = 0, o = 0, a = 0, k = 0;
        int frogs = 0, maxFrogs = 0;

        for (char ch : croakOfFrogs.toCharArray()) {
            if (ch == 'c') {
                c++;
                frogs++;
                if (frogs > maxFrogs) {
                    maxFrogs = frogs;
                }
            } 
            else if (ch == 'r') {
                if (c == 0) return -1; 
                c--;
                r++;
            } 
            else if (ch == 'o') {
                if (r == 0) return -1; 
                r--;
                o++;
            } 
            else if (ch == 'a') {
                if (o == 0) return -1; 
                o--;
                a++;
            } 
            else if (ch == 'k') {
                if (a == 0) return -1; 
                a--;
                
                frogs--;
            } 
            else {
                return -1; 
            }
        }

        if (c != 0 || r != 0 || o != 0 || a != 0) {
            return -1;
        }

        return maxFrogs;
    }


	public static void main(String[] args) {
        String croakOfFrogs = "croakcroa";
        int res = minNumberOfFrogs(croakOfFrogs);  
        System.out.println(res);
    }


}
