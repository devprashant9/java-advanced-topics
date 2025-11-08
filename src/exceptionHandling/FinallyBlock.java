package exceptionHandling;

public class FinallyBlock {
    public static void main(String[] args) {
        try {
            System.out.println(5/ 0);
        } catch (Exception e){
            System.out.println(e);
        } finally {
            System.out.println("I Will Run Independent of Try-Catch");
        }
    }
}

// finally: runs always no matter try runs or catch runs
