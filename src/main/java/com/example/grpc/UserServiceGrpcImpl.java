//$Id$
package com.example.grpc;

import com.example.grpc.user.*;

import io.grpc.stub.StreamObserver;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class UserServiceGrpcImpl extends UserServiceGrpc.UserServiceImplBase{
     
	 public void getUsers(Empty request, StreamObserver<UserList> responseObserver) {
		 try {
			 Connection con=GetConnection.getConnection();
			 String query="Select * from users";
			 PreparedStatement st=con.prepareStatement(query);
			 ResultSet rs=st.executeQuery();
			 UserList.Builder userlist=UserList.newBuilder();
			 while(rs.next()) {
				 User user=User.newBuilder().setId(rs.getInt(1)).setName(rs.getString(2)).setEmail(rs.getString(3)).build();
				 userlist.addUsers(user);
			 }
			  UserList users= userlist.build();
			  responseObserver.onNext(users);
			  responseObserver.onCompleted();
		 }
		 catch(Exception e) {
			 System.out.println("Exception occured !"+e);
		 }
/*		 User user1 = User.newBuilder()
      	        .setId(1)
			        .setName("User1")
			        .setEmail("user1@gmail.com")
			        .build();

			    User user2 = User.newBuilder()
			        .setId(2)
			        .setName("User2")
			        .setEmail("user2@gmail.com")
			        .build();

			    UserList userList = UserList.newBuilder()
			        .addUsers(user1)
			        .addUsers(user2)
			        .build(); */
			 
	 }
	 public void addUser(User request,StreamObserver<Status> responseObserver) {
		 try {
		 Connection con=GetConnection.getConnection();
		 String query="INSERT INTO USERS (username,email) values (?,?)";
		 PreparedStatement st=con.prepareStatement(query);
		 st.setString(1,request.getName());
		 st.setString(2,request.getEmail());
		 st.executeUpdate();
		 System.out.print(request.getId()+" "+request.getName()+" "+request.getEmail());
		 Status message =Status.newBuilder().setStatus("New User Added").build();
		 responseObserver.onNext(message);
		 responseObserver.onCompleted(); 
		 }catch(Exception e) {
			 System.out.println("Exception occured"+e);
		 }
	 }
	 public void updateUser(User request,StreamObserver<Status> responseObserver) {
		 try {
			 Connection con=GetConnection.getConnection();
			 String query="update users set username=?,email=? where userid=?";
			 PreparedStatement st=con.prepareStatement(query);
			 st.setString(1,request.getName());
			 st.setString(2,request.getEmail());
			 st.setLong(3,request.getId());
			 st.execute();
			 System.out.println(request.getId()+" "+request.getName()+" "+request.getEmail());
			 Status message=Status.newBuilder().setStatus("User updation sucessful").build();
			 responseObserver.onNext(message);
			 responseObserver.onCompleted();
		 }catch(Exception e) {
			 System.out.println("Exception occured"+e);
		 }
	 }
	 public void deleteUser(UserID request,StreamObserver<Status> responseObserver) {
		 try {
			 Connection con=GetConnection.getConnection();
			 String query="delete from users where userid=?";
			 PreparedStatement st=con.prepareStatement(query);
			 st.setLong(1,request.getId());
			 st.execute();
			 System.out.println(request.getId());
			 Status message=Status.newBuilder().setStatus("User deleted successful").build();
			 responseObserver.onNext(message);
			 responseObserver.onCompleted();
		 }catch(Exception e) {
			 System.out.println("Exception occured "+e);
		 }
	 }
}
