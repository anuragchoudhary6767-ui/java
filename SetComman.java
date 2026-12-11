import java.util.HashSet;
public class SetComman {
    public static void main(String[] args) {
        int arr[]={1,2,3,5,6,5};
        int arr2[]={1,2,3};
        HashSet<Integer> set=new HashSet();
        for(int x: arr){
            set.add(x);
        }
        System.out.println(set);
     HashSet<Integer> result=new HashSet();
        for (int y: arr2){
            if (set.contains(y)){
                result.add(y);
            }
        }
        System.out.println(result);
    }
}
 