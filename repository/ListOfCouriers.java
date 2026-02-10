package repository;

import domain.Courier;
import domain.CourierStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListOfCouriers implements CourierRepositry{
    private final List<Courier> storage = new ArrayList<>();


    public ListOfCouriers(){
        storage.add( new Courier("Айбар", CourierStatus.BUSY));
        storage.add( new Courier("Орынбасар", CourierStatus.BUSY));
        storage.add( new Courier("Бекали", CourierStatus.FREE));
    }

    @Override
    public Courier findFreeCourier() {
            for (Courier courier : storage) {
                if (courier.getStatus() == CourierStatus.FREE) {
                    courier.setStatus(CourierStatus.BUSY);
                    return courier;
                }
            }
            return null;
    }
}

