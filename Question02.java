//Question02
import java.util.Scanner;
public class Question02 {
  public static void main(String [] args){
    Scanner sc = new Scanner(System.in);

    System.out.print("N = ");
    int N = sc.nextInt();

    int [] arr = new int[N];

    for(int i=0; i<N; i++){
      System.out.print("Enter a number: ");
      int num = sc.nextInt();
      arr[i] = num;
    }

    int targetValue = sc.nextInt();

    boolean find = false;
    int index = 0;

    for(int i=0; i<N; i++){
      if(arr[i] == targetValue){
        find = true;
        index = i;
        break;
      }
    }

    if(find == true){
      System.out.println(targetValue + " is at index " + index);
    }
    else{
      System.out.println("Element not found");
    }
  }
}

