class Vehicle{ //class name Vehicle
   
     // instance variable brand
    private String brand;          
    private String color;
    Vehicle(String brand, String color) {
        this.brand = brand;              // constructor to initialize
        this.color = color;
    }
    public void start() {
        System.out.println("Vehicle Brand: " +brand); // method to start 
        System.out.println("Vehicle color: " +color);
        System.out.println("Vehicle is starting...");// output
       
    }
}

    
    public class IT24034{  // main class  IT24034
        public static void main(String[] args) { // main method 
            Vehicle v1 =new Vehicle(args[0], args[1]); // parameter 
            v1.start(); // call start method 
            
            
        }
    }

