package machineCode.Flipkart.peer_to_peer_delivery;


import machineCode.Flipkart.peer_to_peer_delivery.dashboard.DashboardService;
import machineCode.Flipkart.peer_to_peer_delivery.dashboard.OrdersCountRankingStrategy;
import machineCode.Flipkart.peer_to_peer_delivery.dashboard.RatingRankingStrategy;
import machineCode.Flipkart.peer_to_peer_delivery.notification.EmailVendor;
import machineCode.Flipkart.peer_to_peer_delivery.notification.NotificationService;
import machineCode.Flipkart.peer_to_peer_delivery.notification.SmsVendor;
import machineCode.Flipkart.peer_to_peer_delivery.rating.RatingService;
import machineCode.Flipkart.peer_to_peer_delivery.repository.Registry;
import machineCode.Flipkart.peer_to_peer_delivery.service.*;
import machineCode.Flipkart.peer_to_peer_delivery.service.impl.*;
import machineCode.Flipkart.peer_to_peer_delivery.strategy.FifoAssignmentStrategy;

import java.util.List;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        // -------- Bootstrapping --------
        Registry registry = new Registry();

        NotificationService notificationService =
                new NotificationService(
                        List.of(new EmailVendor(), new SmsVendor())
                );
        AssignmentService assignmentService =
                new AssignmentServiceImpl(registry, new FifoAssignmentStrategy(),notificationService);

        OrderTimeoutService timeoutService =
                new OrderTimeoutServiceImpl(registry, assignmentService);

        CustomerService customerService =
                new CustomerServiceImpl(registry);

        DriverService driverService =
                new DriverServiceImpl(registry, assignmentService);



        RatingService ratingService = new RatingService();

        OrderService orderService =
                new OrderServiceImpl(
                        registry,
                        assignmentService,
                        timeoutService,
                        notificationService
                );

        StatusService statusService =
                new StatusServiceImpl(registry);

        DashboardService dashboardService =
                new DashboardService(registry);

        // -------- Console Loop --------
        Scanner scanner = new Scanner(System.in);
        System.out.println("Peer-to-Peer Delivery System Started");
        System.out.println("Type 'exit' to quit");

        while (true) {
            try {
                System.out.print("> ");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("exit")) {
                    System.out.println("Shutting down...");
                    break;
                }

                handleCommand(
                        input,
                        customerService,
                        driverService,
                        orderService,
                        statusService,
                        dashboardService,
                        ratingService
                );

            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    private static void handleCommand(
            String input,
            CustomerService customerService,
            DriverService driverService,
            OrderService orderService,
            StatusService statusService,
            DashboardService dashboardService, RatingService ratingService) {

        String[] tokens = input.split("\\s+");
        String command = tokens[0].toLowerCase();

        switch (command) {

            case "onboard_customer" -> {
                customerService.onboardCustomer(tokens[1], tokens[2]);
                System.out.println("Customer onboarded");
            }

            case "onboard_driver" -> {
                driverService.onboardDriver(tokens[1], tokens[2]);
                System.out.println("Driver onboarded");
            }

            case "create_order" -> {
                String orderId =
                        orderService.createOrder(tokens[1], tokens[2]);
                System.out.println("Order created: " + orderId);
            }

            case "cancel_order" -> {
                orderService.cancelOrder(tokens[1]);
                System.out.println("Order canceled");
            }

            case "pickup_order" -> {
                orderService.pickUpOrder(tokens[1], tokens[2]);
                System.out.println("Order picked up");
            }

            case "complete_order" -> {
                orderService.completeOrder(tokens[1]);
                System.out.println("Order delivered");
            }

            case "order_status" -> {
                System.out.println(
                        statusService.getOrderStatus(tokens[1])
                );
            }

            case "driver_status" -> {
                System.out.println(
                        statusService.getDriverStatus(tokens[1])
                );
            }

            case "rate_driver" -> {
                String driverId = tokens[1];
                int rating = Integer.parseInt(tokens[2]);
                ratingService.rateDriver(driverId, rating);
                System.out.println("Driver " + driverId + " rated: " + rating);
            }

            case "get_driver_rating" -> {
                String driverId = tokens[1];
                System.out.println(
                        "Average Rating: " + ratingService.getAverageRating(driverId) +
                                ", Total Ratings: " + ratingService.getRatingCount(driverId)
                );
            }

            case "show_top_drivers" -> {
                String strategy = tokens[1].toLowerCase();

                if ("rating".equals(strategy)) {
                    dashboardService
                            .topDrivers(new RatingRankingStrategy(ratingService))
                            .forEach(d ->
                                    System.out.println(
                                            d.getName() +
                                                    " | Avg Rating: " +
                                                    ratingService.getAverageRating(d.getId())
                                    )
                            );

                } else if ("orders".equals(strategy)) {
                    dashboardService
                            .topDrivers(new OrdersCountRankingStrategy(
                                    orderService.getCompletedOrdersCount()
                            ))
                            .forEach(d ->
                                    System.out.println(
                                            d.getName() +
                                                    " | Completed Orders: " +
                                                    orderService.getCompletedOrdersCount()
                                                            .getOrDefault(d.getId(), 0)
                                    )
                            );
                } else {
                    System.out.println("Unknown ranking strategy");
                }
            }
            case "show_all_orders" -> {
                orderService.getAllOrders()
                        .forEach(System.out::println);
            }

            case "show_all_drivers" -> {
                driverService.getAllDrivers()
                        .forEach(System.out::println);
            }

            default -> System.out.println("Unknown command");
        }
    }
}
