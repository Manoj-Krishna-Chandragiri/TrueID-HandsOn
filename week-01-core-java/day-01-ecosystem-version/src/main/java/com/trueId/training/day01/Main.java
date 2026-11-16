package com.trueId.training.day01;

sealed interface PaymentStatus permits Pending, Completed, Failed {}

record Pending(String trackingId) implements PaymentStatus{}
record Completed(String transactionId, double amount) implements PaymentStatus{}
record Failed(String errorCode, String reason) implements PaymentStatus{}

record Order(String orderId, String customerName, PaymentStatus status){}

public class Main{
    public static void processOrder(Order order){
        String result=switch (order.status()){
            case Pending p-> String.format("Pending: Tracking ID %s",p.trackingId());
            case Completed c-> String.format("Success: Tras %s | %.2f",c.transactionId(),c.amount());
            case Failed f-> String.format("Failed: Code [%s] Reason: %s",f.errorCode(),f.reason());
        };
        System.out.println(result);
    }
    public static void main(String[] args) {
        Order ord1=new Order("Ord120","SriRamPrasad",new Pending("TRK01"));
        Order ord2=new Order("Ord121","Chandragiri Manoj Krishna", new Completed("TRAS01",50000.999));
        Order ord3=new Order("Ord122","VinayKarthik",new Failed("Balance Insufficient","Make Proper Current Balance before Payment"));


        processOrder(ord1);
        processOrder(ord2);
        processOrder(ord3);
    }
}