package org.learning;
import java.util.*;
import java.io.*;

public class Hello {
    public static void main(String[] args) {

                Scanner scan = new Scanner(System.in);
                int a = scan.nextInt();
                int b = scan.nextInt();
                int c = scan.nextInt();

                System.out.println(a);
                System.out.println(b);
                System.out.println(c);

                try(BufferedReader br= new BufferedReader(new InputStreamReader(System.in))){
                    String line;
                    if((line=br.readLine())!=null){
                        System.out.println("You entered "+line);
                    }
                }
                catch(Exception e){

                    e.printStackTrace();
                }

            }
        }


