package railway;

public class Passenger {
    private int passengerId;
    private String name;
    private int age;
    private char gender;

Passenger(int passengerId,String name,int age,char gender){
    this.passengerId=passengerId;
    this.name=name;
    this.age=age;
    this.gender=gender;
}

Passenger(){
    passengerId=0;
    name="UNKNOWN";
    age=-1;
    gender='N';
}

    public int getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(int passengerId) {
        this.passengerId = passengerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "passengerId=" + passengerId +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                '}';
    }
}
