import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int largest = arr[0];
        int secondlar = -1;
        for(int i=0;i<n;i++){
            if(arr[i]> largest){
                secondlar = largest;
                largest = arr[i];
            }
            if(arr[i]!=largest && arr[i]>secondlar){
                secondlar = arr[i];
            }
        }
        if(secondlar==-1){
            System.out.println("No");
        }else{
            System.out.println(secondlar);}
    }
}
