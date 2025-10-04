package models;

import java.util.Date;
import java.util.List;

public class Order {
    private int orderId;
    private Customer customer;
    private Date orderDate;
    private List<OrderItem> items;

    public Order(int orderId, Customer customer, Date orderDate, List<OrderItem> items) {
        this.orderId = orderId;
        this.customer = customer;
        this.orderDate = orderDate;
        this.items = items;
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public Date getOrderDate() { return orderDate; }
    public List<OrderItem> getItems() { return items; }
}

