package ee.mihkel.veebipood.controller;

import ee.mihkel.veebipood.entity.Order;
import ee.mihkel.veebipood.entity.Person;
import ee.mihkel.veebipood.entity.Product;
import ee.mihkel.veebipood.repository.OrderRepository;
import ee.mihkel.veebipood.repository.PersonRepository;
import ee.mihkel.veebipood.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private OrderService orderService;

    @GetMapping("orders")
    public List<Order> getOrders(){
        return orderRepository.findAll();
    }

    @PostMapping("orders")
    public Order createOrder(@RequestParam Long personId, @RequestBody List<Product> products){
        Order order = new Order();
        order.setProducts(products);
        order.setCreated(new Date());
        order.setTotal(orderService.calculateCartSum(products));
        Person person = personRepository.findById(personId).orElseThrow();
        order.setPerson(person); // TODO: VÕTAME AUTENTIMISE KAUDU
        return orderRepository.save(order);
    }
}
