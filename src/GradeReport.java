
import java.util.Scanner;

import static java.lang.System.in;

public class GradeReport {
      public static void  main() {
          Scanner in = new Scanner(System.in);


          System.out.println("Enter a mark:");
          int mark = in.nextInt();

          if (mark >= 80) {
              System.out.println("A+");
          }
              else if (mark >= 70) {
               System.out.println("A");

              } else if (mark >= 60 ) {
                  System.out.println("B");

          } else if (mark >= 50) {
                  System.out.println("C");
          } else if (mark >= 40) {
                  System.out.println("D");

          } else {
              System.out.println("F");
          }

              }


          }
