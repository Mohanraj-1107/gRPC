package com.example.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;

public class App 
{
    public static void main( String[] args )
    {
    	try {
            Server server = ServerBuilder.forPort(8081)
            	    .addService(new UserServiceGrpcImpl())
            	    .build();
            
            Server server2= ServerBuilder.forPort(8082).addService(new GreetingServiceImpl()).build();
            
            server.start();
            server2.start();
            
            System.out.println("gRPC Server1 started on port 8081");
            System.out.println("gRPC Server2 started on port 8082");
            server.awaitTermination();
            server2.start();
            
    	}catch(Exception e) {
    		System.out.println("Exception occured ! "+e);
    	}
    }
}
