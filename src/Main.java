import model.*;
import repository.*;
import service.*;

import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        var customerRepo = new InMemoryCustomerRepository();
        var productRepo  = new InMemoryProductRepository();
        var orderRepo    = new InMemoryOrderRepository();

        Notifier notifier = new ConsoleEmailNotifier();

        var customerService = new CustomerService(customerRepo);
        var productService  = new ProductService(productRepo);
        var orderService    = new OrderService(orderRepo, productRepo, notifier);

        Customer ana = customerService.create("Ana", "CPF-0001", "ana@ex.com");
        Customer bob = customerService.create("Luke", "CPF-0002", "luke@ex.com");

        customerService.update(ana.getId(), "Ana Ohama", "ana.ohama@ex.com");

        System.out.println("Clientes:");
        customerService.listAll().forEach(System.out::println);

        Product tshirt = productService.create("Camiseta", "Camiseta de algodão", 50.0);
        Product mug    = productService.create("Caneca", "Caneca de cerâmica", 25.0);

        productService.update(mug.getId(), "Caneca Personalizada", 27.5);

        System.out.println("\nProdutos:");
        productService.listAll().forEach(System.out::println);

        Order order = orderService.createOrder(ana);
        System.out.println("\nPedido criado: " + order.getId() + " | criado em " + order.getCreatedAt() + " | status " + order.getStatus());

        orderService.addItem(order.getId(), tshirt.getId(), 2, 45.0);
        orderService.addItem(order.getId(), mug.getId(), 1, 27.5);

        orderService.changeItemQuantity(order.getId(), tshirt.getId(), 3);

        orderService.removeItem(order.getId(), mug.getId());

        System.out.println("Total do pedido antes de finalizar: R$ " + orderRepo.findById(order.getId()).get().getTotal());

        orderService.finalizeOrder(order.getId());

        orderService.pay(order.getId());

        orderService.deliver(order.getId());

        System.out.println("\nPedido final:");
        System.out.println(orderRepo.findById(order.getId()).get());
    }
}
