package Collection.map;

import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
public class CharFrequency {

	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter the STring");
		String str = sc.nextLine();
		str = str.toUpperCase();
		
		Map<Character, Integer> countingMap = new HashMap<>();
		
		
		for(char ch : str.toCharArray()) {
			
			
			if(countingMap.containsKey(ch)) {
				countingMap.put(ch, countingMap.get(ch) + 1);
			}else {
				countingMap.put(ch, 1);
			}
		}
		
		System.out.println("Printing Char : ");
		for(Map.Entry<Character, Integer> entry : countingMap.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
	}
	
}
