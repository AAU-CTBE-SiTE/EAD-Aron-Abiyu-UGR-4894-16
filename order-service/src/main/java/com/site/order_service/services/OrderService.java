package com.site.order_service.services;

import com.site.order_service.dto.CustomerDTO;
import com.site.order_service.dto.CustomerOrdersResponse;
import com.site.order_service.model.Order;
import com.site.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestClient restClient;

    public OrderService(OrderRepository orderRepository, RestClient restClient) {
        this.orderRepository = orderRepository;
        this.restClient = restClient;
    }

    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public CustomerOrdersResponse getCustomerOrders(String customerId) {

        List<Order> orders = orderRepository.findByCustomerId(customerId);

        CustomerDTO customer = restClient.get()
                .uri("/api/customers/{id}", customerId)
                .retrieve()
                .body(CustomerDTO.class);

        return new CustomerOrdersResponse(customer, orders);
    }
}