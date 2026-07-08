public class Category {
    private int id;
    private String name;
    private String type;
    private Client client;

    public Category(int id, String name, String type, Client client) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.client = client;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public Client getClient() {
        return client;
    }

    public void displayCategory() {
        System.out.println("Category: " + name + " | Type: " + type);
    }
}