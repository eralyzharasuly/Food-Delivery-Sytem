package domain;

public class MenuItem {
    private int id;
    private String food;
    private int prise;

    public MenuItem(int id, String food, int prise){
        this.id = id;
        this.food = food;
        this.prise = prise;
    }

    public int getId(){return id;}

    public String getFood(){return food;}

    public int getPrise(){
        return prise;
    }
}

