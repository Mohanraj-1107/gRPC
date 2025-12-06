package com.example.grpc;

import com.example.grpc.*;


import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class Client {
    public static void main(String[] args) {

   
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 8082)
                                                      .usePlaintext()
                                                      .build();

        GreetingServiceGrpc.GreetingServiceBlockingStub stub = GreetingServiceGrpc.newBlockingStub(channel);
        

        HelloRequest request = HelloRequest.newBuilder()
                                           .setName("Mohan")
                                           .build();
        HelloResponse response = stub.greeting(request);
        System.out.println("Received from server: " + response.getGreeting());

        channel.shutdown();
    }
}
