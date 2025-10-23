public class Hworker implements Worker{
    int hours;

    Hworker(int hours)
    {
        this.hours=hours;

    }

    public int Calculated()
    {
        return hours*1000;
    }

    public void print()
    {
        System.out.println("Работник с почасовой оплатой=1000");
    }
}
