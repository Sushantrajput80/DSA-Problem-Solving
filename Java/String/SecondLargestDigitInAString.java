class Solution {
    public int secondHighest(String s) {
        int max= -1;
        int secondMax= -1;

        for(int i=0; i<s.length(); i++){
                if(s.charAt(i)>='0' && s.charAt(i)<='9'){
            int d= s.charAt(i)-'0';
                    if(d>max){
                       secondMax=max;
                        max=d;
                    }
                    else if(d<max && d>secondMax){
                        secondMax=d;
                    }

                }
        }
        return secondMax;
    }
}
