//$Id$
package com.example.grpc;

import java.util.*;
class wordcount{

    public static void main(String args[]){
         Scanner sc=new Scanner(System.in);
         String sentence=sc.nextLine();
         String arr[]=sentence.split(" ");
         System.out.println("Words count : "+ arr.length);

    }
}