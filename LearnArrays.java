import java.util.Arrays;
public class LearnArrays {
       public static void main(String[] args) {
       int a=1;		
       int b=2;
       int c=3;
       int d=4;
       int e=5;

          int[] marks=new int[5];
          marks[0]=81;
          marks[1]=92;
          marks[2]=94;
          marks[3]=88;
          marks[4]=81;
          int[] scores = {80,50,100,10,78};
          int lengthofArray= scores.length;
          System.out.println(lengthofArray);
          System.out.println("scores in 3rd match is"+scores[2]);
            Arrays.sort(scores);
            System.out.println(scores[2]);
         for (int i=0;i<lengthofArray;i++)
{
              System.out.print(scores[i]);
   }
          System.out.println("Least Value "+scores[0]);
          System.out.println("Largest value"+scores[lengthofArray-1]);

        }

  }