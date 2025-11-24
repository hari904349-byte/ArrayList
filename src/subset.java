import java.util.ArrayList;

public class subset {

    // 1, 2, 3
    public static ArrayList<ArrayList<Integer>> subset(int arr[]){
        ArrayList<ArrayList<Integer>> result=new ArrayList<>();
        result.add(new ArrayList<>()); // []

        for(int x: arr){
            int n=result.size();
            for(int i=0;i<n;i++){
                ArrayList<Integer> a=new ArrayList<>(result.get(i));// it create copy of the result
                a.add(x);

                result.add(a);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int arr[]={1, 2, 3};
        System.out.println(subset(arr));
    }
}
