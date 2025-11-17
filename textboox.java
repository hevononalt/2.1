public class textboox{
    public static void main(String[] args)
    {
        StdOut.println(odd(true, true, true));
    }

    public static int max3(int a, int b, int c){
        if((a>b) && (a>c)) return a;
        else if ((b>c)) return b;
        return c;
    }

    public static double max3(double a, double b, double c){
        if((a>b) && (a>c)) return a;
        else if ((b>c)) return b;
        return c;
    }

    public static boolean odd(boolean a, boolean b, boolean c){
        return !(!(a==b) == c);
    }
    public static boolean majority(boolean a, boolean b, boolean c){
        return a&&b || a&&c || b&&c;
    }
    public static boolean equalLists(int[] a, int[] b){
        if(a.length != b.length) return false;
        for(int i=0;i<a.length;i++){
            if(a[i] != b[i]) return false;
        }
        return true;
    }

    public static boolean areTriangel(double a, double b, double c){
        return (a+b>c) && (a+c>b) && (b+c>a);
    }
    
}