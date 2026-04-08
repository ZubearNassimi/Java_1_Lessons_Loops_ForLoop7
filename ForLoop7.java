package Lessons.Loops;

public class ForLoop7
{
    public static void main(String[]args)
    {
        int i=5;
        for (;i>=-5;i--)
        {
            if (i==0)
            {
                continue;
            }
            System.out.println("The reciprocal of " +i+ " = " +(1./i));
        }
        System.out.println(i);
    }
}

