package domain;

public class Courier {
    private String name;
    private CourierStatus status;

    public Courier(String name, CourierStatus status){
        this.name =name;
        this.status = status;
    }

    public String getName(){
        return name;
    }

    public void setStatus(CourierStatus status){
        this.status=status;
    }

    public CourierStatus getStatus(){
        return status;
    }
}

