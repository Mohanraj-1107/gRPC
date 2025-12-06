//$Id$
package com.example.grpc;

import java.util.Scanner;

import com.example.grpc.user.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class UserClient {
    public static void main(String args[]) {
    	
		ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost",8081).usePlaintext().build();
		
		UserServiceGrpc.UserServiceBlockingStub stub=UserServiceGrpc.newBlockingStub(channel);
		while(true) {
			System.out.println("Enter the choice to perform the User CRUD 1.add 2.getusers 3.updateuser 4.deleteuser");
			Scanner sc=new Scanner(System.in);
			int choice=sc.nextInt();
			switch(choice){
			case 1:
				System.out.println("Add new user");
				System.out.println("Enter the name : ");
				String name=sc.next();
				System.out.println("Enter the Email : ");
				String email=sc.next();
				User user=User.newBuilder().setName(name).setEmail(email).build();
			    Status message=stub.addUser(user);
			    System.out.println(message);
			    break;
			case 2:
				System.out.println("All user list");
				UserList response=stub.getUsers(null);
				System.out.println(response.getUsersList());
				break;
			case 3:
				System.out.println("Enter the details to update ");
				System.out.println("Enter the user id : ");
				int id=sc.nextInt();
				System.out.println("Enter the user name: ");
				String name1=sc.next();
				System.out.println("Enter the Email name: ");
				String email1=sc.next();
				User user1=User.newBuilder().setId(id).setName(name1).setEmail(email1).build();
			    Status message1=stub.updateUser(user1);
			    System.out.println(message1);
			    break;
			case 4:
				 System.out.println("Enter the user id : ");
				 int id2=sc.nextInt();
				 UserID userid =UserID.newBuilder().setId(id2).build();
				 Status message3=stub.deleteUser(userid);
				 System.out.println(message3);
				 break;
			case 5:
				 break;
			default :
				System.out.println("Enter the vaild choice");
				break;
				
			}
		}
	}
}
