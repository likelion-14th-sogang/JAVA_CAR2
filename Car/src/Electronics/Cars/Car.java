package Electronics.Cars;

public class Car {

    private String brand;
    private int speed;

    public Car(String brand){
        this.brand = brand;
        this.speed = 200;
    }

    public Car(String brand, int speed){
        this.brand=brand;
        this.speed=speed;
    }


    public void accelerate() {
        speed += 10;
        System.out.println(brand + " 가속 중! 현재 속도: " + speed + "km/h");
    }


    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed){
        //Car의 speed를 현재 메소드에서 입력받은 speed로 변경
        this.speed = speed;
    }

    public String getBrand(){
        return brand;
    }
}
