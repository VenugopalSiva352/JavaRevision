package org.learning.streams;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class StreamsDemo {
    public static void main(String[] args) {
        OfStreamDemo();

    }
    public static void GenerateStreamDemo(){
        //Lambda implementation of Functional interfaces(Supplier & Consumer)
        Supplier<String> stringSupplier=()-> "Hello Guru!!!";
        Consumer<String> stringConsumer =(str)-> System.out.println(str);
        //Generating new stream using Generate() method and limit the stream using limit().
        Stream<String> stringStream = Stream.generate(stringSupplier);
        stringStream.limit(10)
                .forEach(stringConsumer);
        //Stream.generate(()->"Hello Guru!!!").limit(10).forEach(str->System.out.println(str));
    }
    public static void OfStreamDemo(){
        Consumer<Integer> integerConsumer=(integer)-> System.out.println(integer);
        Function<Integer,String> wordFunction=((integer)->{
            switch(integer) {
                case 1:
                    return "ONE";
                case 2:
                    return "TWO";
                case 3:
                    return "THREE";
                case 4:
                    return "FOUR";
                case 5:
                    return "FIVE";
                case 6:
                    return "SIX";
                case 7:
                    return "SEVEN";
                case 8:
                    return "EIGHT";
                case 9:
                    return "NINE";
                default:
                    return "other";
            }
        });
        //generating new stream using Of()
        Stream<Integer> integerStream = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
            integerStream
                    .filter(integer -> integer>5)
                    .map(wordFunction)
                    .forEach((str)-> System.out.println(str));
        //Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9).forEach(integer->System.out.println(integer));
    }
    public static void ArrayStreamDemo(){
        String[] stringArray={"Ravi","Raju","Surendra","SivaKumar","Sekhar","RamyaSri","Mohan","Sai"};
        //Generating new stream from array
        //map-transforming(Function), filter-condition check(predicate) : Intermediate operations(return another stream
        //Terminal operations: invokes the execution of stream(forEach(),collect(),count(), etc...
        Arrays.stream(stringArray)
                .map(str->str.toUpperCase())
                .filter(str->str.length()>4)
                .forEach(str-> System.out.println(str));
    }






}

