public class stringQuestion {
    public static void main(String[] args) {
        String s="ram ram";
        String s1[]=s.split(" ");
        for(String s2:s1){
            String s4="";
            for(int i=s2.length()-1;i>=0;i--){
                s4=s4+s2.charAt(i);
                if(i==0){
                    System.out.print(s4+" ");
                }
            }
        }
        int arr[]={1,2,3,4,5};
    }
}
