import java.util.Scanner;
public class tda10{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int arr[][]=new int[r][c];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
            arr[i][j]=sc.nextInt();
            }
        }
        
        for(int i=0;i<c;i++)
        {
            int max=arr[i][0];
            for(int j=0;j<r;j++)
            {
                if(arr[j][i]>max)
                {
                    max=arr[j][i];
                }
            }   
            System.out.println(max);
        } 
    }
}