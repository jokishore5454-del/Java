public class Ex {
    public static void main(String[] args) {
        String s="abcabcbb";
    String l=s;
        int p=s.length();
        int k=0;
        for(int i=0;i<p;i++){
                char a=l.charAt(i);
                char b=l.charAt((i+1));
                if(a==b){
                    k+=1;
                }
                
            }
        }
        int o=Math.abs(k-p);
        System.out.println(o);
    }
}

