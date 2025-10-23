public class Pworker  implements Worker{
    int price;
    Pworker(int price)
    {
        this.price=price;
    }

    public int Calculated()
    {
        return (price/100)*25;
    }

   public void print()
    {
        System.out.println("Работник с процентной ставкой= 20%");
    }
}
