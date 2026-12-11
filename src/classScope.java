public class classScope {
    public int add(int a,int b){
        return a+b;
    }
    public int sub(int a, int b){
        return a-b;
    }
}
class Two{
    public int mul(int a, int b){
        return a*b;
    }
    public static void main(String[] args) {
        Two t= new Two();
        int r=t.mul(10,20);
        System.out.println(r);

        // accessing outer class methods
        classScope c= new classScope();
        int r1= c.add(10,20);
        System.out.println(r1);
        int r2= c.sub(20,10);
        System.out.println(r2);
    }
}
