
public class duplicateChar {

        public static void main (String args[])
        {
            String str = "vicky chaudhary";
			int[] hs = new int[123];
			for(int i =0; i<str.size(); i++){
				if(!(str.charAt(i) == ' ')
				
			}
			
			
			
			
			
			
            char[] ch = str.toCharArray();
            System.out.println("Duplicate characters in the string are: ");
            for (int i = 0; i < ch.length; i++) {
                int count = 1;
                for (int j = i + 1; j < ch.length; j++) {
                    if (ch[i] == ch[j] && ch[i] != ' ') {
                        count++;
                        ch[j] = '0'; // replace with '0' to avoid counting again
                    }
                }
                if (count > 1 && ch[i] != '0') {
                    System.out.println(ch[i] + " : " + count);
                }
            }

        }


// Q. 






































    // public static void main(String[] args) {
    //     String str = "hello world";
    //     char ch = 'l';
    //     int count = countChar(str, ch);
    //     System.out.println("The character '" + ch + "' appears " + count + " times in the string.");
    // }

    // public static int countChar(String str, char ch) {
    //     int count = 0;
    //     for (int i = 0; i < str.length(); i++) {
    //         if (str.charAt(i) == ch) {
    //             count++;
    //         }
    //     }
    //     return count;
    // }
}