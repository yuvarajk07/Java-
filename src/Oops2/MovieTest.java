package Oops2;

//Main class to test
public class MovieTest {
public static void main(String[] args) {
   Movie normalMovie = new Movie();
   System.out.println(normalMovie.getFightSequence(2));

   ActionMovie action1 = new ActionMovie();
   System.out.println(action1.getFightSequence(3));
   System.out.println(action1.getFightSequence(4));
   System.out.println(action1.getFightSequence(5));
   System.out.println(action1.getFightSequence(1));
}
}


class Movie {
 public String getFightSequence(int fights) {
     return fights + " fights in that movie";
 }
}


class ActionMovie extends Movie {
 @Override
 public String getFightSequence(int fights) {
     if (fights == 3) {
         return "it has " + fights + " fights it is normal action movie";
     } else if (fights == 4) {
         return "it has " + fights + " fights it is good action movie";
     } else if (fights > 4) {
         return "it has " + fights + " fights it is full packed action movie";
     } else {
         return super.getFightSequence(fights);
     }
 }
}


