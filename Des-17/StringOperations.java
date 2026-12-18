package Desember.String_17;
import java.util.Arrays;
import java.util.Scanner;

public class StringOperations {
    static void main(String[] args) {
        StringOperations obj = new StringOperations();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String : ");
        String str = sc.nextLine();
        System.out.println("Lower case            :"+obj.toLowerCase(str));
        System.out.println("After removing digits : "+obj.removeDigit(str));
        System.out.println("After removing spaces : "+obj.removeSpace(str));
        System.out.println("Removing Special Char : "+obj.removeSpecial(str));
        obj.noOfDigits(str);
        System.out.println("Reverse String        : "+obj.revString(str));
        obj.palindrome("Level");
        obj.anagram("Eleven plus two","Twelve plus one");
        obj.pangram("Pack my box with five dozen liquor jugs");
    }

    public void pangram(String str){
        str = toLowerCase(str);
        str = removeDigit(str);
        str = removeSpace(str);
        str = removeSpecial(str);
        char[] chaarr = str.toCharArray();
        Arrays.sort(chaarr);
        String s = new String(chaarr);
        String ana = "";

        for (int j = 'a'; j <'z' ; j++) {
            if (s.indexOf(j) == -1){
                System.err.println("Sorry Its not pangram.");
                return;
            }

        }
        System.out.println("Its pangram .");
    }

    
    public void anagram(String str,String str2){
        str=toLowerCase(str);
        str=removeDigit(str);
        str=removeSpecial(str);
        str=removeSpace(str);
        str2=toLowerCase(str2);
        str2=removeDigit(str2);
        str2=removeSpecial(str2);
        str2=removeSpace(str2);
        char[] charr1 = str.toCharArray();
        char[] charr2 = str2.toCharArray();
        Arrays.sort(charr1);
        Arrays.sort(charr2);
        String sort1 = new String(charr1);
        String sort2 = new String(charr2);
        if (sort1.equals(sort2)){
            System.out.println("Its Anagram .");
        }else System.out.println("Its not Anagram .");
    }
    public void palindrome(String str){
        str=toLowerCase(str);
        str=removeSpace(str);
        str=removeSpecial(str);
        if (str.equals(revString(str))){
            System.out.println(str+" Its palindrome : ");
        }else {
            System.out.println(str+" Not Palindrome .");
        }

    }
    public String removeSpecial(String str){
        str=toLowerCase(str);
        String special = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch>='a'&&ch<='z'){
                special=special+ch;
            }
        }
        return special;
    }
    public String revString(String str){
        String rev = "";
        for (int i = str.length()-1; i >=0 ; i--) {
            rev = rev + str.charAt(i);
        }
        return rev;
    }
    public void noOfDigits(String str){
        int count = 0 ;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            count++;
        }
        System.out.println("Total no of digits are : "+count);
    }
    public String removeDigit(String str) {
        String rem = "";
        for (int i = 0; i <str.length() ; i++) {
            char ch = str.charAt(i);
            if (ch>=1 && ch<=9){
                continue;
            }else rem=rem+ch;
        }
        return rem;
    }
    public String removeSpace(String str){
        String removespace = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch!=' '){
                removespace=removespace+ch;
            }
        }
        return removespace;
    }
    public String toLowerCase(String str){
        String lower = "";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch>='A'&&ch<='Z'){
                lower=lower+(char)(ch+32);
            }else {
                lower=lower+ch;
            }
        }
        return lower;
    }
}
