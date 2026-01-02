import java.util.Scanner;
public class tda21{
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
        boolean t=true;
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++) 
            {
                if(!(i==j && arr[i][j]==0)&&(i!=j && arr[i][j]==1))
                {
                    t=false;
                    break;
                }
            }
        }
        if(t)
        {
            System.out.println("Identity matrix");
        }
        else
        {
             System.out.println("Not identity matrix");
        }
    }
}