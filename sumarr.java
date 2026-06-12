
 class sumarr{
    public static void main(String[] args){
    int[] n={5,6,7,8,9};
    int sum=0;
    for(int i=0;i<n.length;i++){
        sum+=n[i];
    }
    
        System.out.println("sum of array: "+sum);
    
    double avg=(double) sum/n.length;
    System.out.print("sum: "+sum);
 }
 }
