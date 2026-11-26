package com.site.order_service.dto;

import com.site.order_service.model.Order;
import java.util.List;

public class CustomerOrdersResponse {

    private CustomerDTO customer;
    private List<Order> orders;

    public CustomerOrdersResponse() {
    }

    public CustomerOrdersResponse(CustomerDTO customer, List<Order> orders) {
        this.customer = customer;
        this.orders = orders;
    }

    public CustomerDTO getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDTO customer) {
        this.customer = customer;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}
