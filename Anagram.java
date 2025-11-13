

/** Functions for checking if a given string is an anagram. */
public class Anagram {
	public static void main(String args[]) {
		// Tests the isAnagram function.
		System.out.println(isAnagram("silent","listen"));  // true
		System.out.println(isAnagram("William Shakespeare","I am a weakish speller")); // true
		System.out.println(isAnagram("Madam Curie","Radium came")); // true
		System.out.println(isAnagram("Tom Marvolo Riddle","I am Lord Voldemort")); // true

		// Tests the preProcess function.
		System.out.println(preProcess("What? No way!!!"));
		
		// Tests the randomAnagram function.
		System.out.println("silent and " + randomAnagram("silent") + " are anagrams.");
		
		// Performs a stress test of randomAnagram 
		String str = "1234567";
		Boolean pass = true;
		//// 10 can be changed to much larger values, like 1000
		for (int i = 0; i < 10; i++) {
			String randomAnagram = randomAnagram(str);
			System.out.println(randomAnagram);
			pass = pass && isAnagram(str, randomAnagram);
			if (!pass) break;
		}
		System.out.println(pass ? "test passed" : "test Failed");
	}  

	// Returns true if the two given strings are anagrams, false otherwise.
	public static boolean isAnagram(String str1, String str2) {
		String correctForm1 = preProcess(str1);
		String correctForm2 = preProcess(str2);

		if (correctForm1.length() != correctForm2.length()) {
			return false;
		}

		boolean[] foundIn1 = new boolean[str1.length()];  // Default value is false in Java
		boolean[] foundIn2 = new boolean[str2.length()];
		for (int i = 0; i < correctForm1.length(); i++) {
			for (int j = 0; j < correctForm1.length(); j++) {
				if (correctForm1.charAt(i) == correctForm2.charAt(j) && foundIn2[j] == false) {
					foundIn1[i] = true;
					foundIn2[j] = true;
					break;
				}
			}
		}
		for (int i = 0; i < correctForm1.length(); i++) {
			if (foundIn1[i] == false || foundIn2[i] == false) {
				return false;
			}
		}
		return true;
	}
	   
	// Returns a preprocessed version of the given string: all the letter characters are converted
	// to lower-case, and all the other characters are deleted, except for spaces, which are left
	// as is. For example, the string "What? No way!" becomes "whatnoway"
	public static String preProcess(String str) {
		// Replace the following statement with your code
		String correctForm = "";

		for (int i = 0; i < str.length(); i++) {
			if (Character.isLetter(str.charAt(i))) {
				correctForm += Character.toLowerCase(str.charAt(i));
			}
		}
		return correctForm;
	} 
	   
	// Returns a random anagram of the given string. The random anagram consists of the same
	// characters as the given string, re-arranged in a random order. 
	public static String randomAnagram(String str) {
		// Replace the following statement with your code
		char[] strArr = str.toCharArray();
		for (int i = 0; i < str.length(); i++) {
			int indToSwap = (int) ((Math.random() * str.length()));
			char temp = strArr[indToSwap];
			strArr[indToSwap] = strArr[i];
			strArr[i] = temp;
		}
		String result = new String(strArr);  // Convert to String
		return result;
		
	}
}
