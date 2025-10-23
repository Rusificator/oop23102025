import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Worker [] f;
        Scanner sc=new Scanner(System.in);
        System.out.println("Введите работников: ");
        int k= sc.nextInt();
        f=new Worker[k];
        for(int i=0;i<k;i++)
        {
            System.out.println("1 с часовой оплатой, 2 процент от сделки ");
            int p=sc.nextInt();
            if(p==1)
            {
                System.out.println("Введите кол-во часов: ");
                int h=sc.nextInt();
                Hworker hworker =new Hworker(h);
                f[i]=hworker;
            }
            if(p==2)
            {
                System.out.println("Введите стоимость сделки: ");
                int a=sc.nextInt();
                Pworker pworker= new Pworker(a);
                f[i]=pworker;
            }
        }
        for(int i=0;i<k;i++)
        {f[i].print();
            System.out.println("Оплата составит: "+f[i].Calculated());
        }
    }
}