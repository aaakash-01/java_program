import java.util.Scanner;
public class fcfs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] at  = new int[30];
         int[] bt = new int[30];
         int[] ct = new int[30];
        int[] wt = new int[30];
        int[] tat = new int[30];
        float awt = 0, atat = 0;

         System.out.println("Enter the number of process ; ");
        int n = sc.nextInt();

        System.out.println("Enter the arrival time of the process : ");
        for (int i = 0 ; i<n;i++){
            at[i]= sc.nextInt();
        }
        System.out.println("Enter the burst time of the process  : ");
        for (int i = 0; i < n; i++) {
            bt[i] = sc.nextInt();
        }
        System.out.println("Process \t Burst Time \t Waiting Time \t Turn Around Time ");
        for (int i = 0; i < n; i++) {
            wt[i] = 0;
            tat[i] = 0;
            for (int j = 0; j < i; j++) {
                wt[i] = wt[i] + bt[j];

            }
            tat[i] = wt[i] + bt[i];
            awt += wt[i];
            atat += tat[i];
            System.out.println((i + 1) + "\t\t\t\t" + bt[i] + "\t\t\t \t" + wt[i] + "\t\t\t\t" + tat[i]);

        }
        awt = awt /n;
        atat = atat/n;
        System.out.println("Average Waiting Time =  " + awt);
        System.out.println("Average Turn Around Time = " + atat);

    }
}
