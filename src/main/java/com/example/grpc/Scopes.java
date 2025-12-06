//$Id$
package com.example.grpc;

public class Scopes {
	
	int a , b;

	{
		System.out.println("From Block");
	}
	static {
		System.out.println("From the static Block");
	}
	Scopes(){
		System.out.println("From the constructor");
	}
	
	Scopes(int var1 ,int var2){
		a=var1;
		b=var2;
	}
	
	public static void main(String[] args) {
		   Scopes scope=new Scopes();
		   Scopes scope1=new Scopes(10,20);
		   System.out.println(scope1.a+" "+scope1.b);
	}
}
