//$Id$
package com.example.grpc;

public class InnerClass {
	
	public void print() {
		System.out.println("From inner class 1");
	}
	static class InnerClass2 {
		public static void print() {
			System.out.println("From inner class 2");
		}
	}
	public static void main(String args[]) {
		InnerClass in1=new InnerClass();
        in1.print();
        InnerClass.InnerClass2.print();
	}

}
