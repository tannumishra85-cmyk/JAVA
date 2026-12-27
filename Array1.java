public class Array1 {
    public static void main(String[] args) {
        int[] a = new int[5];
        int[][] b = new int[5][2];
        float[][][] c = new float[2][1][2];

        System.out.println(a.getClass().getName()); // co-responding class name -> [I
        System.out.println(a); // reference variable : random hashcode starting with clasname@

        for (int i : a) {
            System.out.println(i);
        }

        System.out.println("For 2D array : ");
        for (int[] x : b) {
            for (int y : x) {
                System.out.println(y);   
            }
            
        }

        System.out.println("For 3D array : ");
        for (float[][] x : c) {
            for (float[] y : x) {
                for (float z : y) {
                    System.out.println(z);
                }  
            }
        }


        System.out.println(a.length);
        System.out.println(b.length);
        System.out.println(c.length);
    }
}
