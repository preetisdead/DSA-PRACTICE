class Solution {
    public String replaceDigits(String s) {
        String ans="";
        for(int i=0;i<s.length();i++){
            if("0123456789".indexOf(s.charAt(i))!=-1)
                ans +=shift(s.charAt(i-1),s.charAt(i));
                else
                ans +=s.charAt(i);
            
        }
        return ans;
        
    }
    char shift(char a,char b){
        int c=b-'0';
        int n=a+c;
        if(n>122)
        return (char)(n-97);
        else
        return (char)n;    
    }
}