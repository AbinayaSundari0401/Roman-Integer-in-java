import java.util.*;
public class RomanToInteger {
    public static void main(String args[]){
        Scanner in=new Scanner(System.in);
        String str=in.next();
        System.out.print(romanToInt(str));
    }
    public static int romanToInt(String s) {
        int n=0;
        int ans=0;
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            switch(ch){
                case 'I':n=1;break;
                case 'V':n=5;break;
                case 'X':n=10;break;
                case 'L':n=50;break;
                case 'C':n=100;break;
                case 'D':n=500;break;
                case 'M':n=1000;break;
 
            }
            if(n*4 < ans){
                  ans-=n;
            }
            else{
                ans+=n;
            }
        }
        return ans;
    }
}


