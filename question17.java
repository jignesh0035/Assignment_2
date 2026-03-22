public class question17 {
    static class Temperature
{   
    double celsius;
    double fehrenhit;

    double convert(double celsius)
    {
        double result = 0.0;
        if(celsius < (-273.15))
        {
            System.out.println("Invalid temperature");
        }
        else{
            result = ((9.0 * celsius)/5.0 + 32.0);
        }
        return result;
    }
    double convert(double fehrenhit, int type)
    {
       double result = 0.0;
        if(fehrenhit < (-459.67))
        {
            System.out.println("Invalid temprature");
        }
        else{
            result = (fehrenhit - 32.0) * 5.0/9.0;
        }
        return result;
    }
}
    public static void main(String args[]) {
        Temperature f1 = new Temperature();
        //double result = f1.convert(32.7);
        double result = f1.convert(0.0);
        System.out.println(result);
    }
}
