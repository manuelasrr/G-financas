public class Bank {
    private int id;
    private String name;
    private String bacenCode;

    public Bank(int id, String name, String bacenCode) {
        this.id = id;
        this.name = name;
        this.bacenCode = bacenCode;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBacenCode() {
        return bacenCode;
    }

    public void displayBank() {
        System.out.println("Bank: " + name + " | BACEN Code: " + bacenCode);
    }
}