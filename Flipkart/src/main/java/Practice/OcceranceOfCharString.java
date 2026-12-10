package Practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class OcceranceOfCharString {

	public static void countCharByMap(String str) {
		LinkedHashMap<Character, Integer> map = new LinkedHashMap<Character, Integer>();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (!map.containsKey(ch)) {
				map.put(ch, 1);
			} else {
				map.put(ch, map.get(ch) + 1);
			}
		}
		System.out.println(map);
	}

	public static void printDupChar(String st) {
		for (int i = 0; i < st.length(); i++) {
			char ch = st.charAt(i);
			if ((st.indexOf(ch) != st.lastIndexOf(ch)) && st.indexOf(ch) == i) {

				// for duplicate characters printing
				System.out.println("Duplicate characters : " + ch);
			}
		}
	}

	public static void revStrWithoutShiftingspace(String st) {

		String space = st.replaceAll(" ", "");
		int index = space.length() - 1;
		for (int i = 0; i < st.length(); i++) {
			if (st.charAt(i) == ' ')
				System.out.print(" ");
			else
				System.out.print(space.charAt(index--));
		}

	}

	public static void revStrWithoutSpecialChar(String st) {
//	Tes$@i-n-gSe@le	

//	String space = st.replaceAll("[^a-zA-z0-9]", "");
//	int index = space.length() - 1;
		String res = "";
		int index = st.length() - 1;
		for (int i = 0; i < st.length(); i++) {
			if (!(st.charAt(i) >= 'a' && st.charAt(i) <= 'z') || (st.charAt(i) >= 'A' && st.charAt(i) <= 'Z')
					|| (st.charAt(i) >= '0' && st.charAt(i) <= '9')) {
				while (index >= 0) {
					char ch = st.charAt(index--);

					if (Character.isLetterOrDigit(ch)) {
						res = res + ch;
						break;
					}
				}

			} else {
				res = res + st.charAt(i);
			}
		}

		System.out.print(res);

	}

	public static void createStarInEvenNumPlace(String st) {
		// Test5in2g34pra64ce --> Test5in*g3**pra*******ce
		String res = "";
		int count = 1;
		for (int i = 0; i < st.length(); i++) {

			char ch = st.charAt(i);

			if (ch >= '0' && ch <= '9') { // if(Character.isDigit(st.charAt(i)))
				int num = ch - 48;

				if (num % 2 == 0) {
					for (int j = 1; j <= count; j++) {
						res += "*";
					}
					count++;
				} else {
					res += ch;
				}
			} else {
				res += ch;
			}
		}
		System.out.println(res);
	}

	public static void printUniqueChar(String str) {
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (str.indexOf(ch) == str.lastIndexOf(ch)) {

				// for unique characters printing
				System.out.println("Unique characters : " + ch);
			}
		}
	}

	public static void expandtheVarble(String st) {
		// a3b2c5d4-->aaabbcccccdddd
		for (int i = 0; i < st.length() - 1; i = i + 2) {
			char ch = st.charAt(i);
			int index = st.charAt(i + 1) - 48;
			for (int j = 1; j <= index; j++) {
				System.out.print(ch);
			}
		}
	}

	public static void compresstheVarble(String st) {
		// aaabbcccccdddd---->a3b2c5d4
		int count = 1;
		for (int i = 0; i < st.length() - 1; i++) {

			if (st.charAt(i) == st.charAt(i + 1)) {
				count++;
			} else {
				System.out.print(st.charAt(i) + "" + count);
				count = 1;
			}
		}
		System.out.println(st.charAt(st.length() - 1) + "" + count);
	}

	public static void everyFirstLetterCap(String st) {
		// my name is xyz ---> My Name Is Xyz
//		String [] substr=st.split(" ");
//		for (int i = 0; i < substr.length; i++) {
//			substr[i]=substr[i].substring(0,1).toUpperCase()+substr[i].substring(1);
//		}
//		System.out.print(String.join(" ", substr));

		for (int i = 0; i < st.length(); i++) {
			char ch = st.charAt(i);
			if (i == 0 || (st.charAt(i - 1) == ' ') && (ch >= 'a' && ch <= 'z')) {
				ch = (char) (ch - 32);
			}
			System.out.print(ch);
		}

	}

	public static void arrangeTheWordsAccordInt(String st) {
		// my2 hi1 hav3 name5 is4 xyz6 --->hi my hav is name xyz

		String[] substr = st.split(" ");

		String[] res = new String[substr.length];

		for (int i = 0; i < substr.length; i++) {

			String word = substr[i];
			int index = word.charAt(word.length() - 1) - 48; // we converted char to int

			String actualStr = word.substring(0, word.length() - 1);
			res[index - 1] = actualStr;

		}
		System.out.println(Arrays.toString(res));

	}

	public static void sortAccToAlpha(String st) {
//	String[] str = {"Java@12", "Sql", "Malayalam@", "Apple"};
//  Output - [Apple, Java, Malayalam, Sql]

		String[] str = st.split(" ");
		for (int i = 0; i < str.length; i++) {
			str[i] = str[i].replaceAll("[^a-zA-Z]", "");
		}

//		TreeSet<> set=new TreeSet<E>();
		Arrays.sort(str);
		System.out.println(Arrays.toString(str));

	}

	public static void largestPalindrome(String st) {
		String[] str = st.split(" ");

		String largest = "";

		for (int i = 0; i < str.length; i++) {
			int left = 0;
			int right = str[i].length() - 1;

			while (left < right) {

				if (str[i].charAt(left) != str[i].charAt(right)) {
					break;
				}
				left++;
				right--;
			}

			if (str[i].length() > largest.length()) {
				largest = str[i];
			}
		}

		System.out.println(largest);
	}

	public static void removeConsecutiveAlpha(String st) {
		System.out.println(st);
		while (true) {
			boolean found = false;
			for (int i = 0; i < st.length() - 1; i++) {
				if (st.charAt(i) == st.charAt(i + 1)) {
					String res = "";
					for (int j = 0; j < st.length(); j++) {
						if (j != i && j != i + 1) {
							res = res+st.charAt(j);
						}
					}
					st = res;
					System.out.println(st);
					found = true;
					break;
				}
			}
			if (!found) {
				break;
			}
		}
		
		/* another method is:-
		 * ---------------------
		 * System.out.println(st);
		 * for(int i=0;i<st.length()-1;i++){
		 * if(st.charAt(i)==st.charAt(i+1)){
		 * st=st.substring(0,i)+st.substring(i+2);
		 * i=-1;
		 * System.out.println(st);
		 * }
		 *}
		 * 
		 * */
//--------------------------------------------------------------------------------------		
		/* another method :-
		 * ------------------
		 * System.out.println(st); 
		 * String New=""; 
		 * for (int i = 0; i < st.length(); i++){ 
		 * New = New+st.charAt(i); 
		 * if (st.charAt(i)==st.charAt(i+1)) {
		 * st=st.replaceAll(New, ""); 
		 * i=-1; 
		 * System.out.println(st);
		 *   }
		 *     New="";
		 * }
		 */
	}
	
	public static void remv3Consecutive(String st) {
		//aabbcccba ---> aabbcccba,aabbba,aaa
		System.out.println(st);
		  for(int i=0;i<st.length()-1;i++){
		  if(st.charAt(i)==st.charAt(i+1) && st.charAt(i)==st.charAt(i+2)){
		  st=st.substring(0,i)+st.substring(i+3);
		  i=-1;
		  System.out.println(st);
		  }
		 }
	}
	public static void findTriplets() {
	    int[] arr = {1,1,1,2,2,2,3,3,4,4,4,4,3}; //o/p:- 2
	    int count=0;
	    for (int i = 0; i < arr.length - 2; i++) {

	        if (arr[i] == arr[i+1] && arr[i] == arr[i+2]
	                && (i == 0 || arr[i] != arr[i-1])
	                && (i+3 >= arr.length || arr[i] != arr[i+3])) {
	        	count++;
	        }
	    }
        System.out.println(count);
        
        //another method
        int tcount=0;
        for (int i = 0; i < arr.length;) {
			int coount=1;
			int j=i+1;
			while(j<arr.length && arr[i]==arr[j]) {
				coount++;
				j++;
			}
				if (coount==3) {
					tcount++;
				}
				i=j;
		}
        System.out.println("This is another method triplet value "+tcount);
	}
	public static void checkGmail(String st) {
		//in gmail we can't use uppercase,special char,spaces,underscore,hyphen and chars should be 6-30
		//String mail="abcd@gmail.com" o/p:- valid
		//String mail="Abd" o/p:- invalid
		//"Abc@gmail.com" o/p:- invalid
	
		if(!st.endsWith("@gmail.com")) {
			System.out.println("invalid email");
		}
		if (!st.startsWith(".")) {
			System.out.println("Invalid email");
		}
		
		if (st.length() >6 && st.length() <= 30) {
	        System.out.println("Invalid Gmail");
	        return;
	    }
		for (int i = 0; i < st.length(); i++) {
	        char ch = st.charAt(i);
	        if ((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9') || ch == '.') {
	        	continue;
	        } else {
	            System.out.println("Invalid Gmail");
	        }
	    }
		System.out.println("valid gmail.....");
	} 
	public static void checkGmailAnotherMtd(String st) {
		String[] str = st.split("@");
	
		if(str.length==2 && !str[0].startsWith(".") && !str[0].endsWith(".") && !str[0].contains("..") && str[0].matches("^[a-zA-Z0-9.]+$]")) {
			
			if (str[1].equalsIgnoreCase("gmail.com")) {
				
				System.out.println("valid email");
			}else {
				
				System.out.println("Invalid email");
			}
	}else {
		System.out.println("Invalid gmail.....");
	    }
	} 
	public static void anagramStr(String st1,String st2) {
		if (st1.length()==st2.length()) {
			int count=0;
			for (int i = 0; i < st1.length(); i++) {
				st1.charAt(i);
				count++;
				for (int j = 0; j < st2.length(); j++) {
					if (st2.charAt(j)==st1.charAt(i)) {
						count--;
					}
				}
			}
			if (count==0) {
				System.out.println("anagram.....");
			} else {
				System.out.println("not an anagram....");
			}
		}
		else {
			System.out.println("not an anagram.....");
		}
	}
	public static void anagramStrAnotherMtd(String st1,String st2) {
		if (st1.length()==st2.length()) {
			char[] ch1 = st1.toCharArray();
			char[] ch2 = st2.toCharArray();
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			if (Arrays.equals(ch1, ch2)) {
				System.out.println("Anagram....");
			} else {
				System.out.println("not an anagram......");
			}
		}
		else {
			System.out.println("not an anagram.....");
		}
	}
	public static void anagramPairs(String st) {
		//String[] arr={heart,earth,care,race,dude}; o/p:- {[heart,earth],[care,race],[dude]}
		
		String[] starr = st.split(" ");
		
		LinkedHashMap<String, ArrayList<String>> map=new LinkedHashMap<String, ArrayList<String>>();
		for(String str : starr) {
			char[] sort = str.toCharArray();
			Arrays.sort(sort);
			String value=new String(sort);
			if(!map.containsKey(value)) {
				map.put(value, new ArrayList<String>());
				map.get(value).add(str);
			} else {
				map.get(value).add(str);
			}
		}
		System.out.println(map.values());
		
	}
	public static void fetchDuplicateIndex() {
		//o/p:- {1-->[4,6,12] , 2-->[5,11] , 3-->[10] , 4-->[7]}
		int [] arr= {1,2,3,4,1,2,1,4,5,6,3,2,1}; 
//		for (int i = 0; i < arr.length; i++) {
//			int [] count=new int[arr.length];
//			for (int j = i+1; j < arr.length; j++) {
//				if (arr[i]==arr[j]) {
//					count[j]=j;
//				}	
//			}
//			System.out.println(arr[i]+","+Arrays.toString(count));
//		}

		LinkedHashMap<Integer, ArrayList<Integer>> map = new LinkedHashMap<Integer, ArrayList<Integer>>();

		for (int i = 0; i < arr.length; i++) {

		    if (!map.containsKey(arr[i])) {
		        map.put(arr[i], new ArrayList<Integer>());
		    }
		    else {
		    map.get(arr[i]).add(i);
		    }
		}
		map.values().removeIf(ArrayList<Integer>::isEmpty);
			System.out.println(map);

			//Another method:- 
//		LinkedHashMap<Integer, ArrayList<Integer>> map=new LinkedHashMap<Integer, ArrayList<Integer>>();
//		for (int i = 0; i < arr.length; i++) {
//			boolean flag=false;
//			for (int j = i+1; j < arr.length; j++) {
//				if (arr[i]==arr[j] && flag==false) {
//					if (!map.containsKey(arr[i])) {
//						map.put(arr[i], new ArrayList<Integer>());
//					}
//					flag=true;
//					map.get(arr[i]).add(j);
//				}
//			}
//		}
//		System.out.println(map);
		
	}
		    
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter first String......");
//		String st = sc.nextLine();
//		System.out.println("Enter second String......");
//		String st2 = sc.nextLine();

//		char[] str = st.toCharArray(); // convert to char array
//		for (int i = 0; i < st.length(); i++) {// fetching one value
//			int count = 1;
//			for (int j = i + 1; j < st.length(); j++) {
//				if (str[i] == str[j]) {
//					count++;
//					str[j] = '\0';
//				}
//			}
//			if (str[i] != '\0') {
//				System.out.println(str[i] + "---->" + count);
//			}
//
//		}

//		printUniqueChar(st);

//		countCharByMap(st);

//		printDupChar(st);

//		revStrWithoutShiftingspace(st);

//		expandtheVarble(st);

//		compresstheVarble(st);

//		everyFirstLetterCap(st);

//		arrangeTheWordsAccordInt(st);

//		revStrWithoutSpecialChar(st);

//		createStarInEvenNumPlace(st);

//		sortAccToAlpha(st);

//		largestPalindrome(st);
				
//		removeConsecutiveAlpha(st);
		
//		remv3Consecutive(st);
		
//		findTriplets();
		
//		checkGmail(st);
		
//		checkGmailAnotherMtd(st);
		
//		anagramStr( st1, st2);
		
//		anagramStrAnotherMtd(st1,st2);
		
//		anagramPairs(st);
		
		fetchDuplicateIndex();
				
		sc.close();
	}
}
