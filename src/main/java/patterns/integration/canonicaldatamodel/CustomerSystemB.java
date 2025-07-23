package patterns.integration.canonicaldatamodel;

public class CustomerSystemB {
    public String fetchCustomerXml(String id) {
        return "<customer><id>" + id + "</id><fullName>Juan Perez</fullName><contact>juan@example.com</contact></customer>";
    }
}
