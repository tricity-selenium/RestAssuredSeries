package lesson_22_APIChaining;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;


public class Logical1 {

	public static void main(String[] args) {
		
		
		String name = " name is mine deepak";
		String longest="";
		
		String words[] = name.split("\\s");
		System.out.println(words.length);
		
		for(String word :words)
		{
			if(word.length() > longest.length())
			{
				longest = word;
			}
			
		}
		
		System.out.println(longest);
		
		
		
		
		

	}

}
