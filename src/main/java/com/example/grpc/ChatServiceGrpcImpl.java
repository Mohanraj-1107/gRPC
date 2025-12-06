//$Id$
package com.example.grpc;
import java.sql.*;

import com.example.grpc.user.*;

import io.grpc.stub.StreamObserver;

public class ChatServiceGrpcImpl extends ChatServiceGrpc.ChatServiceImplBase {
      
	public void login(LoginUser user,StreamObserver<LoginStatus> responseObserver) {
		try {
		Connection con=GetConnection.getConnection();
		String query="Select * from users where email=?";
		PreparedStatement st=con.prepareStatement(query);
		st.setString(1, query);
		ResultSet rs=st.executeQuery();
		LoginStatus status=null;
		if(rs!=null){
			status=LoginStatus.newBuilder().setStatus("Login Successfull").build();
		}
		else{
		    status=LoginStatus.newBuilder().setStatus("Login Failed").build();
		}
		responseObserver.onNext(status);
		responseObserver.onCompleted();
		}catch(Exception e) {
			System.out.println("Exception occured ! "+e);
		}
	}
}
