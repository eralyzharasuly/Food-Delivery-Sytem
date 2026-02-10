package service.factory;

public class PayByCash extends Pay {
    @Override
    public String paid() {
        return "Отдадите курьеру наличныйми";
    }
}


