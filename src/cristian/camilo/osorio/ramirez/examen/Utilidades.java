package cristian.camilo.osorio.ramirez.examen;

import java.util.Scanner;

public class Utilidades {

	///////////////////////// part 1///////////////////////////////////

	/**
	 * Method to validate if a number is pair
	 * 
	 * @param x
	 * @return boolean
	 */
	private static boolean esPar(int x) {
		return x % 2 == 0;
	}

	/**
	 * Method to validate if a number is negative
	 * 
	 * @param x
	 * @return boolean
	 */
	private static boolean esNegativo(int x) {
		return x < 0;
	}
	///////////////////////// part 2///////////////////////////////////

	/**
	 * Method to ask the user for a numeric value
	 * 
	 * @param texto
	 * @return int
	 */
	private static int pideDatoNumerico(String texto) {
		if (!texto.isEmpty() && !texto.isBlank()) {
			System.out.print(texto);
		}
		Scanner scan = new Scanner(System.in);
		int dato = scan.nextInt();
		return dato;
	}

	/**
	 * Method to find the min value of an array
	 * 
	 * @param numbers
	 * @return int
	 */
	private static int findMin(int[] numbers) {
		int min = numbers[0];
		for (int i = 1; i < numbers.length; i++) {
			if (min > numbers[i]) {
				min = numbers[i];
			}
		}
		return min;
	}

	/**
	 * Method to find the max value of an array
	 * 
	 * @param numbers
	 * @return int
	 */
	private static int findMax(int[] numbers) {
		int max = numbers[0];
		for (int i = 1; i < numbers.length; i++) {
			if (max < numbers[i]) {
				max = numbers[i];
			}
		}
		return max;
	}

	/**
	 * Method to sum all the numbers of an array of integers
	 * 
	 * @param numbers
	 * @return
	 */
	private static int sumArray(int[] numbers) {
		int sum = 0;
		for (int i = 0; i < numbers.length; i++) {
			sum += numbers[i];
		}
		return sum;
	}

	///////////////////////// part 3///////////////////////////////////

	/**
	 * Method to ask the user for a string
	 * 
	 * @param texto
	 * @return string
	 */
	private static String pideDatoCadena(String texto) {
		System.out.println(texto);
		Scanner scan = new Scanner(System.in);
		String dato = scan.nextLine();
		return dato;
	}

	/**
	 * Method to find the number of words in a string
	 * 
	 * @param s
	 * @return int
	 */
	private static int getNumberWords(String s) {
		int value = 0;
		char[] characters = s.toCharArray();
		for (int i = 0; i < characters.length; i++) {
			if (characters[i] == ' ') {
				value++;
			}
		}
		return (++value);
	}

	/**
	 * Method to get the number of vowels from a string
	 * 
	 * @param s
	 * @return int
	 */
	private static int getNumberOfVowel(String s) {
		int num = 0;
		char[] characters = s.toCharArray();
		for (int i = 0; i < characters.length; i++) {
			if (isVowel(characters[i])) {
				num++;
			}
		}
		return num;
	}

	/**
	 * Auxiliary method to know if a character is a vowel in both uppercase or
	 * lowercase
	 * 
	 * @param c
	 * @return boolean
	 */
	private static boolean isVowel(char c) {
		return (c == 'a' || c == 'A' || c == 'e' || c == 'E' || c == 'i' || c == 'I' || c == 'o' || c == 'O' || c == 'u'
				|| c == 'U');
	}

	/**
	 * Method to invert a string
	 * 
	 * @param s
	 * @return String
	 */
	private static String invertString(String s) {
		String invertedString = "";
		for (int i = s.length() - 1; i >= 0; i--) {
			invertedString = invertedString.concat(String.valueOf(s.charAt(i)));
		}
		return invertedString;
	}

	///////////////////////// part 4///////////////////////////////////

	/**
	 * Method to print an array of int without duplicate values
	 * 
	 * @param numbers
	 */
	private static void printArrayWithoutDuplicateValues(int[] numbers) {
		String s = "";
		System.out.print("SinDuplicados=");
		for (int i = 0; i < numbers.length; i++) {
			if (!s.contains(String.valueOf(numbers[i]))) {
				System.out.print(numbers[i] + " ");
				s = s.concat(String.valueOf(numbers[i]));
			}
		}
		System.out.println();
	}

	/**
	 * Method to print the indexes where the K values appear in the array
	 * 
	 * @param numbers
	 */
	private static void printIndexesOfValue(int[] numbers, int k) {
		String s = "";
		for (int i = 0; i < numbers.length; i++) {
			if (numbers[i] == k) {
				s = s.concat(String.valueOf(i) + " ");
			}
		}
		if (s.isEmpty()) {
			System.out.println("NO_ENCONTRADO");
		} else {
			System.out.println("Indices (k=" + k + ") = " + s);
		}

	}
	///////////////////////// part 5///////////////////////////////////

	/**
	 * Method to know if a number is "primo"
	 * 
	 * @param x
	 * @return boolean
	 */
	private static boolean esPrimo(int x) {
		if (x <= 1) {
			return false;
		}
		for (int i = 2; i < Math.sqrt(x); i++) {
			if (x % i == 0) {
				return false;
			}
		}
		return true;
	}

	/***
	 * Method to remove the first and last spaces of the string and if it has more
	 * than 1 space between words remove them and just leave 1 space
	 * 
	 * @param s
	 * @return String
	 */
	private static String normalizaEspacios(String s) {
		String result = "";
		char[] characters = s.trim().toCharArray();
		for (int i = 0; i < characters.length; i++) {
			if (i > 0 && (characters[i - 1] == ' ' && characters[i] == ' ')) {
				continue;
			} else {
				result = result.concat(String.valueOf(characters[i]));
			}
		}
		return result;
	}
	//////////////////////// part 6///////////////////////////////////

	public static void buildMenu() {
		String[] menu = { "Comprobar si un numero es par - impar - negativo", "Sumar numeros, encontrar min y max",
				"Analizar texto", "Operar array", "Comprobar si un numero es primo", "Salir" };
		boolean menuFlag = true;
		while (menuFlag) {
			pintaMenu(menu);
			int option = pideDatoNumerico("");
			switch (option) {
			case 1: {
				part1();
				break;
			}
			case 2: {
				part2();
				break;
			}
			case 3: {
				part3();
				break;
			}
			case 4: {
				part4();
				break;
			}
			case 5: {
				part5();
				break;
			}
			case 6: {
				System.out.println("Adios!");
				menuFlag = false;
				break;
			}
			default:
				System.out.println("Opcion no valida!");
			}
		}
	}


	//////////////////////// method of the menu ///////////////////////////////////

	/**
	 * Method to implement the method that the part 1 of the exam requires
	 */
	private static void part1() {
		int num = pideDatoNumerico("Ingresa el numero a comprobar");
		if (esPar(num)) {
			if (esNegativo(num)) {
				System.out.println("PAR NEGATIVO.");
			} else {
				System.out.println("PAR.");
			}
		} else {
			if (esNegativo(num)) {
				System.out.println("IMPAR NEGATIVO");
			} else {
				System.out.println("IMPAR");
			}
		}
	}

	/**
	 * Method to implement the methods that the part 2 of the exam requires
	 */
	private static void part2() {
		int[] numbers = getArrayOfInt("Ingrese el numero de numeros a introducir");
		System.out.println("Suma=" + sumArray(numbers) + " Min=" + findMin(numbers) + " Max=" + findMax(numbers));
	}

	/**
	 * Method to implement the methods that the part 3 of the exam requires
	 */
	private static void part3() {
		String text = "";
		do {
			text = pideDatoCadena("Ingresa el texto a analizar");
			if (text.isEmpty() || text.isBlank()) {
				System.out.println("Debe ingresar un texto por favor!");
			}
		} while (text.isEmpty() || text.isBlank());
		text = normalizaEspacios(text);
		System.out.println("Vocales=" + getNumberOfVowel(text));
		System.out.println("Palabras=" + getNumberWords(text));
		System.out.println("Invertido=" + invertString(text));
	}

	/**
	 * Method to implement the methods that the part 4 of the exam requires
	 */
	private static void part4() {
		int[] numbers = getArrayOfInt("Ingrese el tamaño del array");
		int k = pideDatoNumerico("Ingresa el numero K a buscar en el arreglo");
		printArrayWithoutDuplicateValues(numbers);
		printIndexesOfValue(numbers, k);
	}

	/**
	 * Method to implement the methods that the part 5 of the exam requires
	 */
	private static void part5() {
		int num = pideDatoNumerico("Ingresa el numero a comprobar");
		System.out.println(esPrimo(num));
	}

	/**
	 * Auxiliary method that is used in part4 and part2 in order to create and
	 * initialize the array with the data that the user is typing
	 * 
	 * @param message
	 * @return int[]
	 */
	private static int[] getArrayOfInt(String message) {
		int sizeArray = 0;
		int[] numbers;
		do {
			sizeArray = pideDatoNumerico(message);
			if (sizeArray <= 0) {
				System.out.println("Por favor ingrese un numero mayor a 0.");
			}
		} while (sizeArray < 0);
		numbers = new int[sizeArray];
		for (int i = 0; i < sizeArray; i++) {
			numbers[i] = pideDatoNumerico("Ingrese el numero " + (i + 1) + ":");
		}
		return numbers;
	}
	
	/**
	 * Method to print a menu with options
	 * 
	 * @param options
	 */
	private static void pintaMenu(String[] options) {
		pintaMenu(options, "Introduce una opcion:");
	}

	/**
	 * Method to print a menu with options and a message
	 * 
	 * @param options
	 * @param message
	 */
	private static void pintaMenu(String[] options, String message) {
		System.out.println("   =========== Menu ===========");
		for (int i = 1; i <= options.length; i++) {
			System.out.println(i + ". " + options[i - 1]);
		}
		System.out.println("   ============================");
		System.out.println(message);
	}

}
