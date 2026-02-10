package domain;

public enum OrderStatus {

    COOKING("Ваш заказ принят, будет готов примерно через "),
    READY("Заказ приготовлен, ищем курьера"),
    PICKED_UP("забрал ваш заказ, прибудет примерно через "),
    DELIVERED("Заказ доставлен по адресу ");

    private final String description;

    OrderStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }


}


