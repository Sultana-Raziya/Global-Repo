package Practice;

public class WthoutBuilt_in {

	public static void removeConsecutiveApha(String st) {

		for (int i = 0; i < st.length() - 1; i++) {

			if (st.charAt(i) == st.charAt(i + 1)) {

				String res = "";

				for (int j = 0; j < st.length(); j++) {
					if (j != i && j != i + 1) {
						res = res + st.charAt(j);
					}
				}

				st = res;
				System.out.println(st);

				i = -1; // Restart checking from beginning
			}
		}
	}

	public static void fetchDuplicateIndex() {

		int[] arr = { 1, 2, 3, 4, 1, 2, 1, 4, 5, 6, 3, 2, 1 };

		for (int i = 0; i < arr.length; i++) {

			boolean alreadyChecked = false;

			// Check whether this element appeared before
			for (int k = 0; k < i; k++) {
				if (arr[i] == arr[k]) {
					alreadyChecked = true;
					break;
				}
			}

			if (alreadyChecked) {
				continue;
			}

			boolean duplicate = false;

			// Find duplicate indexes
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					if (!duplicate) {
						System.out.print(arr[i] + " --> [");
						duplicate = true;
					} else {
						System.out.print(", ");
					}

					System.out.print(j);
				}
			}

			if (duplicate) {
				System.out.println("]");
			}
		}
	}

	public static void main(String[] args) {

		String[] str = { "Java@12", "Sql", "Malayalam@", "Apple" };

		// Step 1: Remove special characters and numbers
		for (int i = 0; i < str.length; i++) {
			String temp = "";

			for (int j = 0; j < str[i].length(); j++) {
				char ch = str[i].charAt(j);

				if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
					temp = temp + ch;
				}
			}

			str[i] = temp;
		}

		// Step 2: Sort strings alphabetically (Bubble Sort)
		for (int i = 0; i < str.length - 1; i++) {
			for (int j = 0; j < str.length - 1 - i; j++) {

				if (str[j].compareTo(str[j + 1]) > 0) {
					String temp = str[j];
					str[j] = str[j + 1];
					str[j + 1] = temp;
				}
			}
		}

		// Step 3: Print output
		System.out.print("[");

		for (int i = 0; i < str.length; i++) {
			System.out.print(str[i]);

			if (i < str.length - 1) {
				System.out.print(", ");
			}
		}

		System.out.println("]");
	}

}
