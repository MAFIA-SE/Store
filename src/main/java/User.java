import java.util.ArrayList;

public class User {
    private final int id;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private String password;
    private ArrayList<Product> products = new ArrayList<>();

    public User(String firstName, String lastName, String email, String gender, String password) {
        this.id = GeneratorId.generateUserId();
        this.firstName = firstName;
        this.lastName = lastName;
        setEmail(email);
        this.gender = gender;
        setPassword(password);
    }

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        this.products.add(product);
    }

    public void showProducts() {
        if (products.isEmpty()) {
            System.out.println("No products in this account yet.");
            return;
        }
        for (Product product : products) {
            System.out.println(product);
        }
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        CheckAccount.checkGmail(email);
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        CheckAccount.checkPassword(password);
        this.password = password;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    public void setProducts(ArrayList<Product> products) {
        if (products == null) {
            throw new IllegalArgumentException("Products array cannot be null.");
        }
        this.products = products;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", gender='" + gender + '\'' +
                ", productsCount=" + products.size() +
                '}';
    }
}