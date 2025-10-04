public class practice {
    public static void main(String[] args) {
        Bike bullet =new Bike(233,"sukablyat");//bullet is an object
        Bike pulsar =new Bike(23,"bullet");
        System.out.println(bullet.mno);
        System.out.println(bullet.name);
        System.out.println(pulsar.name);
        pulsar.Greeting();
        pulsar.name="noob";
        System.out.println(pulsar.name);
    }
    //creating a class
     static class Bike{
        int mno;
        String name;
        Bike(int mno,String name){
            this.mno=mno;
            this.name=name;
        }
        void Greeting(){
            System.out.println("Hello "+this.name+"!");
        }
    }
}