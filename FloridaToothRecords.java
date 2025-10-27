import java.util.Locale;
import java.util.Scanner;

public class FloridaToothRecords {
    // Declaring Constants
    private static final int MAX_PEOPLE = 6;
    private static final int LAYERS = 2;
    private static final int MAX_TEETH = 8;


    /**
     * Main method of the program made to initialize family data, run the menu method, and handle the overall program
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        // Intro message
        System.out.println("Welcome to the Floridian Tooth Records");
        System.out.println("--------------------------------------");

        // Makes sure decimals always print with a dot in the US format
        Locale.setDefault(Locale.US);

        // Used to read user input from the keyboard
        Scanner size = new Scanner(System.in);

        // Step 1: Ask for family size (number of members)
        int familySize = getFamilySize(size);

        // Step 2: Create the data structures for storing names and teeth
        String[] names = new String[familySize]; // names
        char[][][] teeth = new char[familySize][LAYERS][MAX_TEETH]; // tooth data
        int[][] toothCount = new int[familySize][LAYERS]; // number of teeth per layer

        // Step 3: Collect names and teeth info
        collectFamilyData(size, names, teeth, toothCount);

        // Step 4: Run the main menu (Print, extract, root, or exit)
        mainMenuLoop(size, names, teeth, toothCount);

        // Closes the scanner when finished
        size.close();
    } // end of main method



    /**
     * Prompt the user for and validate the number of members in the users family in the range of 1-6.
     * @param size user input
     * @return
     */
    private static int getFamilySize(Scanner size) {
        System.out.print("Please enter number of people in the Family : ");
        int familySize = size.nextInt(); // reads the number
        size.nextLine(); // this consumes the leftover newline

        // keeps asking the user for input until a valid number is entered
        while (familySize < 1 || familySize > MAX_PEOPLE) {
            System.out.print("Invalid number of people, try again : ");
            familySize = size.nextInt();
        }
        size.nextLine();
        return familySize;
    } // end of getFamilySize method



    /**
     * Collects each family members names, upper teeth records, and lower teeth records
     * @param data scanner for user input
     * @param names array for family names
     * @param teeth 3D array for storing teeth data
     * @param toothCount array to store the number of teeth entered for each layer
     */
    private static void collectFamilyData(Scanner data, String[] names, char[][][] teeth, int[][] toothCount){
        int index;
        for (index = 0; index < names.length; index++) {
            System.out.print("Please enter the name for family member " + (index + 1) + " : ");
            names[index] = data.nextLine().trim();

            // for the uppers
            readRow(data, names[index], index, 0, teeth, toothCount);

            // for the lowers
            readRow(data, names[index], index, 1, teeth, toothCount);
        } // end of for loop
    } // end of collectFamilyData method



    /**
     * Reads and validates a row of teeth for a family member at a time
     * @param row scanner for user input
     * @param memberName name of the family members
     * @param personIndex index of the family members
     * @param layerIndex 0 for uppers, 1 for lowers
     * @param teeth 3D array for storing the teeth data
     * @param toothCounts array that stores the count of teeth entered by the user
     */
    private static void readRow(Scanner row, String memberName, int personIndex, int layerIndex, char[][][] teeth, int[][] toothCounts) {
        String layerLabel;
        layerLabel = (layerIndex == 0) ? "uppers" : "lowers";

        boolean firstTime = true; // to print the main prompt only once
        boolean valid = false; // loop until we get a valid input

        while (!valid) {
            if (firstTime) {
                System.out.print("Please enter the " + layerLabel + " for " + memberName + " : ");
                firstTime = false;
            } // end of if

            String toothRow = row.nextLine().trim();

            if(!validateTeethTypes(toothRow)) {
                System.out.print("Invalid teeth types, try again : ");
                //next input replaces toothString
                continue;
            } // end of if
            if (toothRow.length() > MAX_TEETH) {
                System.out.print("Too many teeth, try again : ");
                continue;
            } // end of if

            // stores uppercase chars in 3D array
            toothRow = toothRow.toUpperCase(Locale.US);
            int index;
            for (index = 0; index < toothRow.length(); index++) {
                teeth[personIndex][layerIndex][index] = toothRow.charAt(index);
            }
            toothCounts[personIndex][layerIndex] = toothRow.length();
            break; // exits the loop once data is valid
        } // end of while loop

    } // end of readRow method



    /**
     * Accepts only the letters I, B, and M in any case.  0 teeth is allowed.
     * @param toothString input for the string og teeth
     * @return
     */
    private static boolean validateTeethTypes(String toothString) {
        int index;
        for (index = 0; index < toothString.length(); index++) {
            char upperCase;
            upperCase = Character.toUpperCase(toothString.charAt(index));
            if (upperCase != 'I' && upperCase != 'B' && upperCase != 'M') {
                return false;
            }
        } // end of for loop
        return true;
    } // end of validateTeethTypes method



    /**
     * main program menu loop which accepts and processes user choices until exit
     * @param records scanner for user input
     * @param names array for family members names
     * @param teeth 3D array for storing teeth fata
     * @param toothCount array storing tooth count
     */
    private static void mainMenuLoop(Scanner records, String[] names, char[][][] teeth, int[][] toothCount) {

        boolean exit = false; // controls the outer menu cycle

        while (!exit) {
            // Shows the menu once per cycle
        System.out.print("\n(P)rint, (E)xtract, (R)oot, e(X)it : ");
        String line;
        line = records.nextLine();

        boolean gotValid = false; // controls the inner validation loop

        while (!gotValid) {
            // If the press enter or give an empty string, it treats it as invalid
            if (line.isEmpty()) {
                System.out.print("Invalid menu option, try again : ");
                continue;
            }//end of if loop

            char choice = Character.toUpperCase(line.charAt(0));
            if (choice == 'P' || choice == 'E' || choice == 'R' || choice == 'X') {
                // handles invalid choices
            switch (choice) {
                case 'P':
                    printFamily(names, teeth, toothCount);
                    break;
                case 'E':
                    extractTooth(records, names, teeth, toothCount);
                    break;
                case 'R':
                    reportRootCanalOccurrence(teeth, toothCount);
                    break;
                case 'X':
                    System.out.print("\nExiting the Floridian Tooth Records :-)");
                    return;
            } //end of switch
            break;
        } else{
                // an invalid input just shows the error message and doesn't repeat the menu prompt
            System.out.print("Invalid menu option, try again : ");
            line = records.nextLine();
            } // end of else
        }
    } // end of bigger while
} // end of mainMenuLoop method



    /**
     * prints all family members teeth records in the example format provided
     * @param names array of family members names
     * @param teeth 3D array storing teeth data
     * @param toothCount array storing tooth counts
     */
    private static void printFamily(String[] names, char[][][] teeth, int[][] toothCount) {
        System.out.println();
        int personIndex;
        int index;
        for (personIndex = 0; personIndex < names.length; personIndex++) {
            System.out.println(names[personIndex]);
            //for the uppers
            System.out.print(" Uppers: ");
            if (toothCount[personIndex][0] == 0) {
                System.out.println();
            } else {
                System.out.print(" ");
                for (index = 0; index < toothCount[personIndex][0]; index++) {
                    System.out.print((index + 1) + ":" + teeth[personIndex][0][index]);
                    if (index < toothCount[personIndex][0] - 1){
                        System.out.print(" ");
                    }//end of if
                } //end of for
                System.out.println();
            } //end of if-else
            //for the lowers now
            System.out.print(" Lowers: ");
            if (toothCount[personIndex][1] == 0) {
                System.out.println();
            } else {
                System.out.print(" ");
                for (index = 0; index < toothCount[personIndex][1]; index++) {
                    System.out.print((index + 1) + ":" + teeth[personIndex][1][index]);
                    if (index < toothCount[personIndex][1] - 1) {
                        System.out.print(" ");
                    } //end of if
                } // end of for
                System.out.println();
            } // end of if else
        }//end of overall for loop
    } //end of printFamily method



    /**
     * Prompts the user to extract a tooth, then validates input, and updates the record after
     * @param userInput scanner for user input
     * @param names array of family members names
     * @param teeth 3D array storing teeth data
     * @param toothCount array storing tooth count
     */
    private static void extractTooth(Scanner userInput, String[] names, char[][][] teeth, int[][] toothCount) {
        int personIndex;
        int layerIndex;
        int max;
        int toothNum;
        personIndex = promptForMember(userInput, names); // chooses family member
        layerIndex = promptForLayer(userInput); // chooses upper/lower teeth layer
        max = toothCount[personIndex][layerIndex]; // the number of teeth available

        System.out.print("Which tooth number : ");
        while (true) {
            toothNum = promptForToothNumber(userInput);
            // Checks if tooth number is valid or not
            if (toothNum < 1 || toothNum > max) {
                System.out.print("Invalid tooth number, try again : ");
                continue;
            } //end of if
            // Checks if tooth already is missing or not
            if (teeth[personIndex][layerIndex][toothNum - 1] == 'M') {
                System.out.print("Missing tooth, try again : ");
                continue;
            }//end of if

            //this now performs the extraction
            teeth[personIndex][layerIndex][toothNum -1] = 'M';
            break;
        } // end of while loop
    } //end of extractTooth method



    /**
     * Prompts the user to select a valid family member by name
     * @param userInput scanner for user input
     * @param names array of the family members names
     * @return index of the selected family member
     */
    private static int promptForMember(Scanner userInput, String[] names){
        String target;
        int index;
        System.out.print("Which family member : ");
        target = userInput.nextLine().trim();
        while (true) {
            index = findMemberIndexByName(names, target);
            if (index >= 0) {
                return index;
            } //end of if loop
            System.out.print("Invalid family member, try again : ");
            target = userInput.nextLine().trim();
        } //end of while loop
    } //end of promptForMember method



    /**
     * Prompts the user to select a valid tooth layer which is either upper or lower
     * @param userInput scanner for user input
     * @return 0 for upper, 1 for lower
     */
    private static int promptForLayer(Scanner userInput) {
        String layerInput;
        char layerChoice;
        System.out.print("Which tooth layer (U)pper or (L)ower : ");
        layerInput = userInput.nextLine().trim();
        while (true) {
            if(!layerInput.isEmpty()) {
                layerChoice = Character.toUpperCase(layerInput.charAt(0));
                if (layerChoice == 'U') {
                    return 0;
                }
                if (layerChoice == 'L') {
                    return 1;
                }
            } //end of if
            System.out.print("Invalid layer, try again : ");
            layerInput = userInput.nextLine().trim();
        } //end of while loop
    } // end of promptForLayer method



    /**
     * Prompts for a tooth number from the user and validates it as an integer
     * @param userInput scanner for user input
     * @return tooth number entered by the user
     */
    private static int promptForToothNumber(Scanner userInput) {
        int toothNumber;
        while (!userInput.hasNextInt()) {
            userInput.next(); // discards invalid inputs
            System.out.print("Invalid tooth number, try again : ");
        } //end of while
        toothNumber = userInput.nextInt();
        userInput.nextLine(); // consumes the new line
        return toothNumber;
    } //end of promptForToothNumber method



    /**
     * Finds a family members index by name provided and is not case-sensitive
     * @param names array of the family members names
     * @param input input string to search
     * @return index if found, -1 otherwise
     */
    private static int findMemberIndexByName(String[] names, String input) {
        int index;
        for (index = 0; index < names.length; index++) {
            if (names[index].equalsIgnoreCase(input)) {
                return index;
            } //end of if
        }//end of for loop
        return -1;
    } //end of the findMemberIndexByName method



    /**
     * Calculates and prints the root canal occurrences for the family inputted using the equation Ix^2 + Bx - M
     * provided
     * @param teeth 3D array storing teeth data
     * @param toothCount array storing tooth count
     */
    private static void reportRootCanalOccurrence(char[][][] teeth, int[][] toothCount) {
        int I; //incisor amount of teeth
        int B; //bicuspid amount of teeth
        int M; //missing amount of teeth
        double discriminant;
        double sqrtDiscriminant;
        double firstRoot;
        double secondRoot;
        double linearRoot;

        I = countTypeAcrossFamily(teeth, toothCount, 'I');
        B = countTypeAcrossFamily(teeth, toothCount, 'B');
        M = countTypeAcrossFamily(teeth, toothCount, 'M');

        // quadratic equation Ix2 + Bx - M application
        //solve Ix2 + Bx - M
        if (I != 0) {
            discriminant = (double) B * B + 4.0 * I * M;
            sqrtDiscriminant = Math.sqrt(discriminant);
            firstRoot = (-B + sqrtDiscriminant) / (2.0 * I);
            secondRoot = (-B - sqrtDiscriminant) / (2.0 * I);
            System.out.printf("One root canal at %.2f%n", firstRoot);
            System.out.printf("Another root canal at %.2f%n", secondRoot);
        } else if (B != 0) {
            // Linear Bx - M = 0 -> x = M / B
            linearRoot = (double) M / (double) B;
            System.out.printf("One root canal at %.2f%n", linearRoot);
            System.out.printf("Another root canal at %.2f%n", linearRoot);
        } else {
            //equation reduces to -M = 0 (no x), no defined numeric roots either
            System.out.println("One root canal at 0.00");
            System.out.println("Another root canal at 0.00");
        } //end of if else
    } //end of the reportRootCanalOccurrence method



    /**
     * Counts the total number of a given tooth type which is either I, M, or B across the whole family
     * @param teeth 3D array that stores teeth data
     * @param toothCount array storing tooth count
     * @param target character that represents tooth type
     * @return total count of the specified type
     */
    private static int countTypeAcrossFamily(char[][][] teeth, int[][] toothCount, char target) {
        int total;
        int person;
        int layer;
        int index;

        total = 0;
        for (person = 0; person < teeth.length; person++) {
            for (layer = 0; layer < LAYERS; layer++) {
                for (index = 0; index < toothCount[person][layer]; index++) {
                    if (teeth[person][layer][index] == target) {
                        total++;
                    } //end of if
                } //end of for 3
            } //end of for 2
        } //end of for 1
        return total;
    } //end of countTypeAcrossFamily method

} // end of public class FloridaToothRecords
