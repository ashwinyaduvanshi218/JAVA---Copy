package ASHWIN;
class vehicle{
    public void start(){
        System.out.println("vehichle start without key or button ");
    } 
}
class car extends vehicle{
    public void start(){
        System.out.println("car start....");
        
    }

}
class bike extends vehicle{

}
public class methodoverR {
    public static void main(String[] args){
        vehicle v;
        v=new car();
        v.start();
        v= new bike();
        v.start();
    }
    
}
