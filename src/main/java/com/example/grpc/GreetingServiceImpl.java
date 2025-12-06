//$Id$
package com.example.grpc;

import com.example.grpc.HelloRequest;
import com.example.grpc.GreetingServiceGrpc;
import com.example.grpc.*;
import io.grpc.stub.StreamObserver;

public class GreetingServiceImpl extends GreetingServiceGrpc.GreetingServiceImplBase{
     
	@Override
    public void greeting(HelloRequest request, StreamObserver<HelloResponse> responseObserver) {
        String message = "Hello, " + request.getName();
        HelloResponse response = HelloResponse.newBuilder()
                                              .setGreeting(message)
                                              .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
