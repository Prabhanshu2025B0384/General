public class wrapper {
    public static void main(String[] args) {
        Integer a=new Integer(45);
        Integer b=new Integer(47);
        swap(a,b);
        System.out.println(a);
        System.out.println(b);
    }
    static void swap(Integer a,Integer b){
        Integer temp=a;
        a=b;
        b=temp;
    }
}