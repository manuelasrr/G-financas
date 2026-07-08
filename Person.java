public abstract class Person {
    private String name;
    private Document document;
    private Email email;
    private Phone phone;

    public Person(String name, Document document, Email email, Phone phone) {
        setName(name);
        setDocument(document);
        setEmail(email);
        setPhone(phone);
    }

    public String getName() {
        return name;
    }

    public Document getDocument() {
        return document;
    }

    public Email getEmail() {
        return email;
    }

    public Phone getPhone() {
        return phone;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        this.name = name;
    }

    public void setDocument(Document document) {
        if (document == null) {
            throw new IllegalArgumentException("Document cannot be null.");
        }
        this.document = document;
    }

    public void setEmail(Email email) {
        if (email == null) {
            throw new IllegalArgumentException("Email cannot be null.");
        }
        this.email = email;
    }

    public void setPhone(Phone phone) {
        if (phone == null) {
            throw new IllegalArgumentException("Phone number cannot be null.");
        }
        this.phone = phone;
    }

    public void getInfoPerson() {
        System.out.println("Name: " + name);
        System.out.println("Document: " + document);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }
}
