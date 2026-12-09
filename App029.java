import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App029 {
   public static void main(String[] args) {
        Optional<List<Integer>> optional = getList();
        if(optional.isPresent()){
          IO.println("Elements in list : ");
          optional.get().forEach(
               (ele)->IO.print(ele+"\t")
          );
        }else{
          IO.print("List is empty");
        }
   }

   public static Optional<List<Integer>> getList(){

       Scanner sc = new Scanner(System.in);
       IO.println("1. Enter Elements in List\n2. Keep List Null");
       IO.print("Your Option : ");
       int option = sc.nextInt();
       List<Integer> list;
       if(option==1){
          IO.println("Enter elements in List");
          list = new ArrayList<Integer>();
          for(int i=0;i<5;i++){
              list.add(sc.nextInt());
          }
       }else{
           list = null;
       }
     
        Optional<List<Integer>> optional = Optional.ofNullable(list);
        return optional;
   }
}

/*


1. Enter Elements in List
2. Keep List Null
Your Option : 1
Enter elements in List
20
30
40
50
60
Elements in list : 
20      30      40      50      60

*/
