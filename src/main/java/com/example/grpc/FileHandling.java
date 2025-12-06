//$Id$
package com.example.grpc;
import java.io.*;

public class FileHandling {
	
	public static void inputStreamMethods() throws Exception {
		FileInputStream in=null;
    	FileOutputStream out=null;
    	in =new FileInputStream("/Users/mohan-23529/Documents/cassandraLog.txt");
    	File outfile=new File("/Users/mohan-23529/Documents/streamgenerated.txt");
    	 out=new FileOutputStream(outfile);
    	 int data;
    	 while((data=in.read())!=-1) {
    	    out.write((char)data);
    	 }
    	 System.out.println("File copied successfully");
    	 out.flush();
    	 
    	 if(in!=null) {
    		 in.close();
    	 }
    	 if(out!=null) {
    		 out.close();
    	 }
	}
	public static void bufferMethods() throws Exception{
		
		BufferedInputStream in=new BufferedInputStream(new FileInputStream("/Users/mohan-23529/Documents/cassandraLog.txt"));
		File file=new File("/Users/mohan-23529/Documents/streamgenerated1.txt");
		BufferedOutputStream out=new BufferedOutputStream(new FileOutputStream(file));
		int data;
		while((data=in.read())!=-1) {
			System.out.print("..");
			out.write((char)data);
		}
		System.out.println("File copied successfully");
		out.flush();
		out.close();
		in.close();
	}
	/*public static void fileReaderAndWriter()throws Exception{
		FileReader read=new FileReader("/Users/mohan-23529/Documents/cassandraLog.txt");
		File file=new File("/Users/mohan-23529/Documents/Filereader.txt");
		FileWriter write=new FileWriter(file);
	}*/
	public static void dataInputStream() throws Exception{
		int arr[]= {1,2,3,4,5,6,7,8};
		String arr1[]={"t","t","t","t","t","t","t","t"};
		double arr2[]= {1.00,2.00,3.00,4.00,5.00,6.00,7.00,8.00};
		File file=new File("/Users/mohan-23529/Documents/DataStream.txt");
		DataOutputStream out =new DataOutputStream(new FileOutputStream(file));
		for(int i=0;i<arr.length;i++) {
			out.writeInt(arr[i]);
			out.writeUTF(arr1[i]);
			out.writeDouble(arr2[i]);
		}
	}
    public static void main(String args[]) throws Exception {
    	dataInputStream();
    }
}
