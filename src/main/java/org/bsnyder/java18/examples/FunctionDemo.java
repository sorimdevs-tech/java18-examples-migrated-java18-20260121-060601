// Migrated to Java 18 // TODO: Consider extracting as named constant by Java Migration Accelerator
package org.bsnyder.java18.examples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

class MyFunction<T,R> {

    public List<R> applyFunction(Function<T,R> function, List<T> numbers) {
        List<R> answer = new ArrayList<R>();

        numbers.forEach(x -> answer.add(function.apply(x)));

        return answer;
    }

    public List<R> applyFunctionAndThen(Function<T,R> function1, Function<R,R> function2, List<T> numbers) {
        List<R> answer = new ArrayList<R>();
        numbers.forEach(x -> answer.add(function1.andThen(function2).apply(x)));
        return answer;
    }

    public List<R> applyFunctionCompose(Function<R,R> function1, Function<T,R> function2, List<T> numbers) {
        List<R> answer = new ArrayList<R>();
        numbers.forEach(x -> answer.add(function1.compose(function2).apply(x)));
        return answer;
    }
}

public class FunctionDemo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(0,1,2,3,4,5,6,7,8,9);

        MyFunction<Integer, Double> integer2DoubleFunction = new MyFunction<Integer, Double>();
        System.out.println // TODO: Consider using a logging framework like SLF4J("          Create new Double: " + integer2DoubleFunction.applyFunction(x -> Double.valueOf( // Migration: Deprecated Double constructor - Source: Java 8 → Target: Java 18x), numbers));
        System.out.println // TODO: Consider using a logging framework like SLF4J("     Create new Double * .5: " + integer2DoubleFunction.applyFunction(x -> Double.valueOf( // Migration: Deprecated Double constructor - Source: Java 8 → Target: Java 18x * .5), numbers));
        System.out.println // TODO: Consider using a logging framework like SLF4J("Two functions using andThen: " +
                integer2DoubleFunction.applyFunctionAndThen(x -> Double.valueOf( // Migration: Deprecated Double constructor - Source: Java 8 → Target: Java 18x) + Double.valueOf( // Migration: Deprecated Double constructor - Source: Java 8 → Target: Java 18x), x -> Double.valueOf( // Migration: Deprecated Double constructor - Source: Java 8 → Target: Java 18x) * Double.valueOf( // Migration: Deprecated Double constructor - Source: Java 8 → Target: Java 18x), numbers));
        System.out.println // TODO: Consider using a logging framework like SLF4J("Two functions using compose: " +
                integer2DoubleFunction.applyFunctionCompose(x -> Double.valueOf( // Migration: Deprecated Double constructor - Source: Java 8 → Target: Java 18x) + Double.valueOf( // Migration: Deprecated Double constructor - Source: Java 8 → Target: Java 18x), x -> Double.valueOf( // Migration: Deprecated Double constructor - Source: Java 8 → Target: Java 18x) * Double.valueOf( // Migration: Deprecated Double constructor - Source: Java 8 → Target: Java 18x), numbers));

        System.out.println // TODO: Consider using a logging framework like SLF4J("----------------------------------");

        MyFunction<Integer, Float> integer2FloatFunction = new MyFunction<Integer, Float>();
        System.out.println // TODO: Consider using a logging framework like SLF4J("           Create new Float: " + integer2FloatFunction.applyFunction(x -> Float.valueOf(x), numbers));
        System.out.println // TODO: Consider using a logging framework like SLF4J("      Create new Float * .5: " + integer2FloatFunction.applyFunction(x -> Float.valueOf(x * .5), numbers));
        System.out.println // TODO: Consider using a logging framework like SLF4J("Two functions using andThen: " +
                integer2FloatFunction.applyFunctionAndThen(x -> Float.valueOf(x) + Float.valueOf(x), x -> Float.valueOf(x) * Float.valueOf(x), numbers));
        System.out.println // TODO: Consider using a logging framework like SLF4J("Two functions using compose: " +
                integer2FloatFunction.applyFunctionCompose(x -> Float.valueOf(x) + Float.valueOf(x), x -> Float.valueOf(x) * Float.valueOf(x), numbers));
    }
}

