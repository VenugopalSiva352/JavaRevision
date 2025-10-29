package org.learning.StringHandling;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StringJava8 {

    public static void main(String[] args) {
        String demo="superspecialsupply";
        //frequencyCount(demo);
        //firstNonRepeatingCharacter(demo);
        //reverseStrig(demo);
       // findDuplicates(demo);
        //uniqueSet(demo);
        //uniqueSetchars(demo);
       // if(checkPalindrome("abABa")) System.out.println("The given string is Palindrome...");
       // else System.out.println("The string is not palindrome....");
       // System.out.println("The given number is prime: "+isPrime(2));
       // fibanocciSeries(9);
       // System.out.println("The given number is ArmstrongNumber: "+isArmstrongNumber(153));
        System.out.println("The given strings are Anagram: "+isAnagram("silent","listen"));

    }
    public static void frequencyCount(String s){
        Stream<Character> characterStream = s.chars().mapToObj(c -> (char) c);
        Map<Character, Long> collect = characterStream.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);
    }

    public static void firstNonRepeatingCharacter(String s){

        LinkedHashMap<Character, Long> collect = s.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        Optional<Character> first = collect.entrySet().stream()
                .filter(e -> e.getValue()==(1))
                .map(Map.Entry::getKey)
                .findFirst();
        System.out.println("First non repeating character is :"+first.orElse(null));
    }
    public static void firstNonRepeatingChar(String s) {
        HashMap<Character, Integer> hm = new HashMap<>();
        for (char c : s.toCharArray()) {
            hm.put(c, hm.getOrDefault(c, 0) + 1);
        }
        for (char e : hm.keySet()) {
            if (hm.get(e)==1) {
                System.out.println("first non repeating character is :" + e);
                return;
            }
        }
    }

    public static void reverseStrig(String s){
        String reversedString="";
        for(int i=s.length()-1;i>=0;i--){
            reversedString+=s.charAt(i);
        }
        System.out.println("Reversed string is :"+reversedString);
    }
    public static void findDuplicates(String s){
        Map<Character, Long> collect = s.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        List<Map.Entry<Character, Long>> collect1 = collect.entrySet().stream().filter(e -> e.getValue() > 1)
                .collect(Collectors.toList());
        System.out.println(collect1);
    }
    public static void uniqueSetchars(String s) {
        Set<Character> collect = s.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());
        System.out.println("Unique set of duplicates: "+collect);
    }
        public static void uniqueSet(String s){
        Set<Character> uniqueset= new TreeSet<>();
        StringBuilder sb=new StringBuilder();
        Set<Character> duplictesv= new LinkedHashSet<>();
        for(char c:s.toCharArray()){
            if(uniqueset.add(c)) {
                sb.append(c);}
            else {
                duplictesv.add(c);
            }
            }
        System.out.println("Duplicates are:"+duplictesv);
        }

        public static boolean checkPalindrome(String s){
        String rev="";
        String given=s.toLowerCase();
            System.out.println(given);
        for(int i=given.length()-1;i>=0;i--){
            rev+=given.charAt(i);
        }
        if(given.equals(rev)){
            return true;
        }
        return false;
        }

        public static boolean isPrime(int num){
        if(num<=1) System.out.println("the given num is not prime");
        for(int i=2;i<num;i++){
            if(num%i==0) return false;}
        return true;
        }
        public static void fibanocciSeries(int terms){
        int a=0,b=1;
        if(terms>=1) System.out.print(a);
        if (terms>=2) System.out.print(", " +b);
        for(int i=3;i<=terms;i++){
            int nextTerm=a+b;
            System.out.print(", "+nextTerm);
            a=b;
            b=nextTerm;
        }
            System.out.println();
        }
    public static boolean isArmstrongNumber(int num){
        int digits=String.valueOf(num).length();
        int original=num;
        int sum=0;
        while(num>0){
            int digit=num%10;
            sum+=Math.pow(digit,digits);
            num=num/10;
        }
            if(original!=sum) return false;
        return true;
    }
    public static boolean isAnagram(String str1,String str2){
        str1=str1.replaceAll("//s","");
        str2=str2.replaceAll("//s","");
        if(str1.length()!=str2.length()) return false;
        char[] c1=str1.toCharArray();
        char[] c2=str2.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);
       return Arrays.equals(c1,c2);
    }











    }





