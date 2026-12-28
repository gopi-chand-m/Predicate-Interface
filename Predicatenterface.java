package com.predefinedfunctionalinterfaces;

import java.util.function.Predicate;

public class Predicatenterface {

	public static void main(String[] args) {
		Predicate<Integer> isEven=i->i%2==0;
		System.out.println(isEven.test(10));
		
		
		Predicate<Integer> isOdd=i->i%2==1;
		System.out.println(isOdd.test(9));
		
		
		Predicate<Integer> isPositive=i->i>0;
		System.out.println(isPositive.test(-1));
		
		Predicate<Integer> isAdult=i->i>=18;
		System.out.println(isAdult.test(24));
		
		Predicate<String> startsWith=i->i.startsWith(i) ;
		System.out.println(startsWith.test("Java"));
		
	}

}
