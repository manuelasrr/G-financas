import java.time.LocalDateTime;

public class Client extends Person {
    private int id;
    private LocalDateTime registrationDate;
    private ClientStatus status;
    private final String passwordHash;

    public Client(int id, String name, Document document, Email email, Phone phone,
                  LocalDateTime registrationDate, ClientStatus status, String passwordHash) {
        super(name, document, email, phone);
        this.id = id;
        this.registrationDate = registrationDate;
        this.status = status;
        this.passwordHash = passwordHash;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public ClientStatus getStatus() {
        return status;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void activate() {
        this.status = ClientStatus.ACTIVE;
    }

    public void block() {
        this.status = ClientStatus.BLOCKED;
    }

    public void displayClient() {
        System.out.println("Client ID: " + id);
        getInfoPerson();
        System.out.println("Registration date: " + registrationDate);
        System.out.println("Status: " + status);
    }
}