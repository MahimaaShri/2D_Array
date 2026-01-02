import java.util.Scanner;
public class tda23{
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
        for(int i=0;i<r;i++)
        {
            for(int j=i+1;j<c;j++)
            {
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        for(int i=0;i<r;i++)
        {
            int s=0,e=r-1;
            while(s<e)
            {
                int temp=arr[s][i];
                arr[s][i]=arr[e][i];
                arr[e][i]=temp;
                s++;
                e--;
            }
        }
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
            System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}