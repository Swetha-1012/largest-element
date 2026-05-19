public class LargestEle{
public static void main(String[] args){
int n[]={2,8,15,1,4};
int largest=n[0];
for(int i=0;i<n.length;i++){
if(n[i]>largest)
largest=n[i];
}
System.out.println("Largest="+largest);
System.out.println("largest get modified");
}
}
