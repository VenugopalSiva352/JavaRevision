package org.learning.streams;

import java.time.LocalDate;
import java.util.Scanner;

public class D {


    int p;
    private int q;
    protected int r;
    public int s;

    private void test(){
        System.out.println("something...");
    }
//    private static void m(int x) {
//        System.out.println("int version");
//    }
//
//    private static void m(char x) {
//        System.out.println("char version");
//    }

//    public static void main(String [] args) {
//        int i = '5';
//        System.out.println(i);
//        m(i);
//        m('5');
    //}

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        System.out.println(Math.sqrt(sc.nextInt()));
        while(true){
            int n= sc.nextInt();
            if(n==-1){
                break;
            }
            if(isPrime(n)){
                System.out.println("Prime");
            }else{
                System.out.println("Not Prime");
            }
        }


    }

    static boolean isPrime(int n){
        if(n<2){
            return false;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}