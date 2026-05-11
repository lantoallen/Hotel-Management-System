import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.io.*;
import java.time.*;
import java.time.format.*;

public class Finals_C1A_Lanto_Malaluan_Raymundo {
    static Scanner input = new Scanner(System.in);
    static final String CLIENT_FILE = "CLIENT.txt";
    static final String RESERVE_FILE = "RESERVE.txt";
    static final String CHECKEDIN_FILE = "CHECKED-IN.txt";
    static final String CANCELLED_FILE = "CANCELLED.txt";
    static final String RECEPTIONIST_PASSWORD = "DHMReception321";
    static final String MANAGER_PASSWORD = "LMRManager131426";

    static final String STATUS_CHECKED_IN = "Guest Checked-In";
    static final String STATUS_CANCELLED = "Cancelled";
    static final String STATUS_NOT_CHECKED_IN = "Not Checked-In";

    static final String contactNumberRegex = "^(09|\\+639)\\d{9}$";
    static final String emailAddressRegex = "^[\\w.\\-]+@[\\w\\-]+\\.[a-zA-Z.]{2,}$";
    static final String dateFormat = "uuuu/MM/dd";
    static final String clientRecordFormat = "\n%-15s %-35s %-35s %-15s %-15s";
    static final String reservationRecordFormat = "%-11s %-10s %-35s %-20s %-15s %-10s %-10s %-10s %-10s %-10s %-10s %-10s %-20s %-15s\n";

    // ARRAYS OF FACILITIES
    static final String[] FACILITY_NAMES = { "Single Room", "Double", "King", "Suite" };
    static final double[] FACILITY_PRICES = { 1500.00, 2000.00, 3000.00, 4000.00 };
    static final int[] FACILITY_MAX_PAX = { 2, 3, 4, 6 };

    // --------------------------------------------
    public static void main(String[] args) {
        boolean programRunning = true;
        while (programRunning) {
            System.out.println("------------- DLSL HOTEL MANAGEMENT PROGRAM --------------");
            System.out.println("--------- Powered by: Lanto, Malaluan, Raymundo ----------");
            System.out.println("\nSelect User Type:");
            System.out.println("[1] Client");
            System.out.println("[2] Receptionist");
            System.out.println("[3] Manager");
            System.out.println("[0] Exit");
            int userChoice = validateNumberInput("Choice: ");

            switch (userChoice) {
                case 1:
                    clientFunction();
                    break;
                case 2:
                    receptionistFunction();
                    break;
                case 3:
                    managerFunction();
                    break;
                case 0:
                    System.out.println("Thank you for using the DLSL Hotel Management Program. \nExiting Program...");
                    programRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try Again");
                    break;
            }
        }
    }

    static void clientFunction() {
        while (true) {
            System.out.println("\n--- CLIENT MENU ---");
            System.out.println("[1] Register");
            System.out.println("[2] Make a Reservation");
            System.out.println("[0] Back");
            int clientChoice = validateNumberInput("Choice: ");
            switch (clientChoice) {
                case 1:
                    registerClient();
                    break;
                case 2:
                    makeReservation();
                    break;
                case 0:
                    System.out.println("Exiting Client Menu");
                    return;
                default:
                    System.out.println("Invalid choice. Try Again");
            }
        }
    }

    static void receptionistFunction() {

        System.out.print("Enter receptionist password: ");
        String inputtedPass = input.nextLine();

        if (!inputtedPass.equals(RECEPTIONIST_PASSWORD)) {
            System.out.println("Wrong password. Access denied!");
            return;
        }
        System.out.println("Access granted!");
        while (true) {
            System.out.println("\n--- RECEPTIONIST MENU ---");
            System.out.println("[1] View All Clients");
            System.out.println("[2] View Reservations");
            System.out.println("[3] Sort Reservations");
            System.out.println("[4] Filter Reservations");
            System.out.println("[5] Check-in Reservation");
            System.out.println("[0] Exit");

            int receptionistChoice = validateNumberInput("Choice: ");

            switch (receptionistChoice) {
                case 1:
                    viewClients();
                    break;
                case 2:
                    viewReservations();
                    break;
                case 3:
                    sortReservations();
                    break;
                case 4:
                    filterReservations();
                    break;
                case 5:
                    checkInGuest();
                    break;
                case 0: {
                    System.out.println("Exiting Receptionist Menu");
                    return;
                }
                default:
                    System.out.println("Invalid choice. Try Again");
            }
        }
    }

    static void managerFunction() {

        System.out.print("Enter Manager Password: ");
        String inputtedPass = input.nextLine();

        if (!inputtedPass.equals(MANAGER_PASSWORD)) {
            System.out.println("Wrong Password. Access denied!");
            return;
        }

        System.out.println("Access granted!");

        while (true) {
            System.out.println("\n--- MANAGER MENU ---");
            System.out.println("[1] View All Clients");
            System.out.println("[2] View Reservations");
            System.out.println("[3] Sort Reservations");
            System.out.println("[4] Filter Reservations");
            System.out.println("[5] View Checked-in Guests");
            System.out.println("[6] Cancel Reservation");
            System.out.println("[7] View Cancellations");
            System.out.println("[0] Exit");

            int managerChoice = validateNumberInput("Choice: ");

            switch (managerChoice) {
                case 1:
                    viewClients();
                    break;
                case 2:
                    viewReservations();
                    break;
                case 3:
                    sortReservations();
                    break;
                case 4:
                    filterReservations();
                    break;
                case 5:
                    viewCheckedIns();
                    break;
                case 6:
                    cancelReservation();
                    break;
                case 7:
                    viewCancellations();
                    break;
                case 0:
                    System.out.println("Exiting Manager Menu");
                    return;
                default:
                    System.out.println("Invalid choice. Try Again");
            }
        }
    }

    static void registerClient() {
        System.out.println("---Registration---\n");
        boolean isValid = false;
        while (!isValid) {
            System.out.print("Full Name: ");
            String fullName = input.nextLine();
            System.out.print("Address: ");
            String address = input.nextLine();
            String contactNumber = validateStringInput(contactNumberRegex, "Contact Number(+639xxxxxxxxx or 09xxxxxxxxx): ", "Invalid contact number. Try again.");
            String emailAddress = validateStringInput(emailAddressRegex, "Email Address: ", "Invalid Email Address. Try again.");

            String clientID = generateClientId();
            String clientDetails = String.format("%s|%s|%s|%s|%s", clientID, fullName, address, contactNumber, emailAddress);
            appendToFile(CLIENT_FILE, clientDetails);
            System.out.println("Registration Complete");
            System.out.println("Here is your Client ID: " + clientID);
            isValid = true;
        }
    }

    static void makeReservation() {
        String clientID, reservationDate, paymentStatus, fullName;
        int facilityReserved, numOfGuests, numOfSpecificFacility, maxPax, paymentOption;
        double roomCost, extraPeopleCost, mealCost, totalCost, remainingBalance, paidAmount = 0.00;

        char isRegistered, availedLunchMeal, availedDinnerMeal;

        System.out.println("---Reservation---");
        isRegistered = validateYesOrNo("Are you a registered client?(y/n): ");

        if (isRegistered == 'n') {
            System.out.println("Please register First: ");
            registerClient();
            return;
        } else if (isRegistered == 'y') {
            System.out.print("Enter your ClientID: ");
            clientID = input.nextLine().trim();
            String clientName = findClient(clientID);

            if (clientName == null) {
                System.out.printf("ClientID %s is not found. Try again.\n", clientID);
                return;
            } else {
                fullName = clientName;
                System.out.printf("Welcome %s!\n", fullName);
            }

            reservationDate = getValidDate(dateFormat, "What date will be your reservation(YYYY/MM/DD): ", "Invalid Date. Try Again");
            printFacilitiesMenu();
            facilityReserved = validateIntRange(1, 4, "Which facility will you reserve: ", "Invalid Facility Choice. Try again.");
            numOfGuests = validateIntRange(1, Integer.MAX_VALUE, "How many will occupy the facility?: ", "Input cannot be less than or equal to 0.");
            numOfSpecificFacility = validateIntRange(1, Integer.MAX_VALUE, String.format("How many %s/s will you reserve?: ", FACILITY_NAMES[facilityReserved - 1]), "Input cannot be less than or equal to 0.");
            roomCost = FACILITY_PRICES[facilityReserved - 1] * numOfSpecificFacility;
            maxPax = FACILITY_MAX_PAX[facilityReserved - 1] * numOfSpecificFacility;

            extraPeopleCost = calculateExtraPersonCharge(numOfGuests, maxPax);

            System.out.println("\nMeal Options (Breakfast is FREE):");
            availedLunchMeal = validateYesOrNo("Include Lunch? (y/n): ");
            availedDinnerMeal = validateYesOrNo("Include Dinner? (y/n): ");

            mealCost = calculateMealCost(availedLunchMeal, availedDinnerMeal, numOfGuests);
            totalCost = calculateTotalReservationCost(roomCost, extraPeopleCost, mealCost);

            System.out.println("---Reservation Summary---");
            System.out.printf("Facility Name\t: %s x%d\n", FACILITY_NAMES[facilityReserved - 1], numOfSpecificFacility);
            System.out.printf("Room Cost\t: P%.2f%n", roomCost);
            if (numOfGuests > maxPax) {System.out.printf("Extra Pax\t: %d x P500 = P%.2f\n", numOfGuests - maxPax, extraPeopleCost);}
            System.out.printf("Meal Cost\t: P%.2f\n", mealCost);
            System.out.printf("TOTAL\t\t: P%.2f\n", totalCost);

            System.out.println("\nPayment Options:");
            System.out.printf("[1] 30%% = P%.2f%n", totalCost * 0.30);
            System.out.printf("[2] 50%% = P%.2f%n", totalCost * 0.50);
            System.out.printf("[3] Full = P%.2f%n", totalCost);

            paymentOption = validateIntRange(1, 3, "Choose payment option (1-3): ", "Invalid Payment Option Choice");

            switch (paymentOption) {
                case 1:
                    paidAmount = (totalCost * 0.3);
                    break;
                case 2:
                    paidAmount = (totalCost * 0.5);
                    break;
                case 3:
                    paidAmount = totalCost;
                    break;
                default:
                    break;
            }
            remainingBalance = totalCost - paidAmount;
            if (remainingBalance == 0) {
                paymentStatus = "PAID_IN_FULL";
            } else {
                paymentStatus = "WITH_BALANCE";
            }

            String reservationNumber = generateReservationNumber();
            String reservationDetails = String.format("%s|%s|%s|%s|%s|%d|%d|%s|%s|%.2f|%.2f|%.2f|%s|%s",
                    reservationNumber, clientID, fullName, reservationDate, FACILITY_NAMES[facilityReserved - 1],
                    numOfGuests, numOfSpecificFacility, (availedLunchMeal == ('y') ? "Yes" : "No"),
                    (availedDinnerMeal == ('y') ? "Yes" : "No"), totalCost, paidAmount, remainingBalance,
                    paymentStatus, STATUS_NOT_CHECKED_IN);
            appendToFile(RESERVE_FILE, reservationDetails);

            System.out.println("\nReservation confirmed!");
            System.out.println("Reservation Number: " + reservationNumber);
            System.out.printf("Remaining Balance: P%.2f%n", remainingBalance);
        }
    }

    static void viewClients() {
        List<String> lines = readFile(CLIENT_FILE);
        if (lines.isEmpty()) {
            System.out.println("No records available");
        } else {
            System.out.print("---------------------------CLIENT RECORDS---------------------------");
            System.out.printf(clientRecordFormat, "Client ID", "Client Name", "Address", "Phone Number",
                    "Email Address");
            for (String line : lines) {
                String info[] = line.split("\\|");
                if (info.length >= 5) {
                    System.out.printf(clientRecordFormat, info[0], info[1], info[2], info[3], info[4]);
                }
            }
            System.out.println();
        }
    }

    static void viewReservations() {
        List<String> lines = readFile(RESERVE_FILE);
        if (lines.isEmpty()) {
            System.out.println("No records available");
        } else {
            printHeader("---------------------------RESERVATION RECORDS---------------------------");
            for (String line : lines) {
                String info[] = line.split("\\|");
                printReservationDetails(info);
            }
        }
    }

    static void sortReservations() {
        List<String> lines = readFile(RESERVE_FILE);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat);

        lines.sort(Comparator.comparing(line -> {
            try {
                return LocalDate.parse(line.split("\\|")[3], formatter);
            } catch (Exception e) {
                return LocalDate.MAX;
            }
        }));

        if (lines.isEmpty()) {
            System.out.println("No records available");
        } else {
            printHeader("---------------------------SORTED RECORDS---------------------------");

            for (String line : lines) {
                String info[] = line.split("\\|");
                printReservationDetails(info);
            }
        }
    }

    static void filterReservations() {
        List<String> lines = readFile(RESERVE_FILE);
        int filterChoice = validateIntRange(1, 2, "\n--- FILTER OPTIONS ---\n[1] Paid In Full\n[2] With Balance\nChoice: ", "Invalid Option. Try again.");
        boolean headerPrinted = false;
        if (lines.isEmpty()) {
            System.out.println("No records available");
        } else {
            for (String line : lines) {
                String info[] = line.split("\\|");

                if (filterChoice == 1 && info[12].equals("PAID_IN_FULL")) {
                    if (!headerPrinted) {
                        printHeader("---------------------------PAID IN FULL RECORDS---------------------------");
                        headerPrinted = true;
                    }
                    printReservationDetails(info);
                } else if (filterChoice == 2 && info[12].equals("WITH_BALANCE")) {
                    if (!headerPrinted) {
                        printHeader("---------------------------WITH BALANCE RECORDS---------------------------");
                        headerPrinted = true;
                    }
                    printReservationDetails(info);
                }
            }

            if (!headerPrinted) {
                System.out.println("No matching reservations found.");
            }
        }
    }

    static void checkInGuest() {

        System.out.print("Enter Reservation Number or Name to check in: ");
        String reserveNumOrName = input.nextLine().toLowerCase();

        List<String> lines = readFile(RESERVE_FILE);
        List<String> updated = new ArrayList<>();

        boolean reservationFound = false;

        for (String line : lines) {
            String[] info = line.split("\\|");

            boolean isMatch = info.length >= 14 &&
                    (info[0].toLowerCase().equals(reserveNumOrName)
                            || info[2].toLowerCase().contains(reserveNumOrName));

            if (isMatch) {
                reservationFound = true;

                System.out.printf("Found reservation: [%s] %s on %s (%s)\n",
                        info[0], info[2], info[3], info[4]);

                if (info[13].equals(STATUS_CANCELLED)) {
                    System.out.println("Already cancelled.\n");
                    updated.add(line);

                } else if (info[13].equals(STATUS_CHECKED_IN)) {
                    System.out.println("Already checked in.\n");
                    updated.add(line);

                } else {
                    char confirm = validateYesOrNo("Check-in this reservation? (y/n): ");

                    if (confirm == 'y') {
                        info[13] = STATUS_CHECKED_IN;
                        line = String.join("|", info);

                        appendToFile(CHECKEDIN_FILE, line);
                        updated.add(line);
                        System.out.println("Checked-in successfully!\n");

                    } else {
                        updated.add(line);
                    }
                }

            } else {
                updated.add(line);
            }
        }

        rewriteFile(RESERVE_FILE, updated);

        if (!reservationFound) {
            System.out.println("Reservation not found.");
        }
    }

    static void viewCheckedIns() {
        List<String> lines = readFile(CHECKEDIN_FILE);
        if (lines.isEmpty()) {
            System.out.println("No records available");
        } else {
            printHeader("---------------------------CHECKED-IN RECORDS---------------------------");
            for (String line : lines) {
                String info[] = line.split("\\|");
                printReservationDetails(info);
            }
        }
    }

    static void cancelReservation() {

        System.out.print("Enter Reservation Number or Name to cancel: ");
        String reserveNumOrName = input.nextLine().toLowerCase();

        List<String> lines = readFile(RESERVE_FILE);
        List<String> updated = new ArrayList<>();

        boolean reservationFound = false;

        for (String line : lines) {
            String[] info = line.split("\\|");

            boolean isMatch = info.length >= 14 && (info[0].toLowerCase().equals(reserveNumOrName)
                    || info[2].toLowerCase().contains(reserveNumOrName));

            if (isMatch) {
                reservationFound = true;

                System.out.printf("Found reservation: [%s] %s on %s (%s)\n",
                        info[0], info[2], info[3], info[4]);

                if (info[13].equals(STATUS_CANCELLED)) {
                    System.out.println("Already cancelled.\n");
                    updated.add(line);

                } else if (info[13].equals(STATUS_CHECKED_IN)) {
                    System.out.println("Already checked in.\n");
                    updated.add(line);

                } else {
                    char confirm = validateYesOrNo("Cancel this reservation? (y/n): ");

                    if (confirm == 'y') {
                        info[13] = STATUS_CANCELLED;
                        line = String.join("|", info);

                        appendToFile(CANCELLED_FILE, line);
                        updated.add(line);
                        System.out.println("Cancelled successfully!\n");

                    } else {
                        updated.add(line);
                    }
                }

            } else {
                updated.add(line);
            }
        }

        rewriteFile(RESERVE_FILE, updated);

        if (!reservationFound) {
            System.out.println("Reservation not found.");
        }
    }

    static void viewCancellations() {
        List<String> lines = readFile(CANCELLED_FILE);
        if (lines.isEmpty()) {
            System.out.println("No records available");
        } else {
            printHeader("---------------------------CANCELLED RECORDS---------------------------");
            for (String line : lines) {
                String info[] = line.split("\\|");
                printReservationDetails(info);
            }
        }
    }

    static List<String> readFile(String filename) { // FUNCTION TO READ THE FILE
        List<String> lines = new ArrayList<>();
        File file = new File(filename);

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                System.out.println("Error creating file.");
            }
            return lines;
        }

        try (BufferedReader fileRead = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = fileRead.readLine()) != null) {
                if (!line.trim().isEmpty())
                    lines.add(line.trim());
            }
        } catch (IOException e) {
            System.out.println("Error reading file: ");
        }
        return lines;
    }

    static String findClient(String clientId) { // FUNCTION TO FIND CLIENT
        List<String> lines = readFile(CLIENT_FILE);
        for (String line : lines) {
            String[] parts = line.split("\\|");
            if (parts.length >= 5 && parts[0].equalsIgnoreCase(clientId))
                return parts[1];
        }
        return null;
    }

    // ---------------FUNCTIONS TO GENERATE CLIENT ID AND RESERVATION NUMBER
    static String generateClientId() {
        List<String> lines = readFile(CLIENT_FILE);
        int max = 0;
        for (String line : lines) {
            if (line.trim().isEmpty())
                continue; // skip empty lines
            String[] parts = line.split("\\|");
            if (parts.length == 0)
                continue; // skip malformed lines
            String id = parts[0].trim();
            if (!id.startsWith("C"))
                continue; // skip if no valid ID prefix
            try {
                int num = Integer.parseInt(id.substring(1));
                if (num > max)
                    max = num;
            } catch (NumberFormatException e) {
                continue; // skip unparseable entries
            }
        }
        return String.format("C%04d", max + 1);
    }

    static String generateReservationNumber() {
        List<String> lines = readFile(RESERVE_FILE);
        int max = 0;
        for (String line : lines) {
            if (line.trim().isEmpty())
                continue; // skip empty lines
            String[] parts = line.split("\\|");
            if (parts.length == 0)
                continue; // skip malformed lines
            String id = parts[0].trim();
            if (!id.startsWith("TR"))
                continue; // skip if no valid ID prefix
            try {
                int num = Integer.parseInt(id.substring(2));
                if (num > max)
                    max = num;
            } catch (NumberFormatException e) {
                continue; // skip unparseable entries
            }
        }
        return String.format("TR%04d", max + 1);
    }
    // ---------------END---------------

    // ---------------FUNCTIONS TO APPEND INFORMATION TO FILES---------------
    static void appendToFile(String file, String data) {
        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write(data + "\n");
        } catch (Exception e) {
            System.out.print("An error occurred");
        }
    }

    static void rewriteFile(String file, List<String> lines) {
        try (FileWriter fw = new FileWriter(file, false)) {
            for (String line : lines)
                fw.write(line + "\n");
        } catch (Exception e) {
            System.out.print("An error occurred");
        }
    }
    // ---------------END---------------

    // --------------FUNCTIONS TO VALIDATE USER INPUTS---------------
    public static int validateNumberInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input. Try Again");
            }
        }
    }

    public static String validateStringInput(String regex, String prompt, String tryAgainMessage) {
        Pattern pattern = Pattern.compile(regex);
        while (true) {
            System.out.print(prompt);
            String stringInput = input.nextLine().trim();
            Matcher matcher = pattern.matcher(stringInput);

            if (matcher.matches()) {
                return stringInput;
            } else {
                System.out.println(tryAgainMessage);
            }
        }
    }

    public static int validateIntRange(int min, int max, String prompt, String tryAgainMessage) {
        int num;
        do {
            num = validateNumberInput(prompt);
            if (num < min || num > max) {
                System.out.println(tryAgainMessage);
            }
        } while (num < min || num > max); //
        return num;
    }

    public static char validateYesOrNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = input.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("Input cannot be empty. Try Again.");
                continue;
            }

            char yesOrNo = Character.toLowerCase(line.charAt(0));

            if (yesOrNo == 'y' || yesOrNo == 'n') {
                return yesOrNo;
            }

            System.out.println("Only y or n is allowed. Try Again");
        }
    }

    public static String getValidDate(String dateFormat, String prompt, String tryAgainMessage) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat).withResolverStyle(ResolverStyle.STRICT);
        while (true) {
            System.out.print(prompt);
            String dateStr = input.nextLine().trim();
            try {
                LocalDate date = LocalDate.parse(dateStr, formatter);

                if (date.isBefore(LocalDate.now())) {
                    System.out.println("Input a valid date. Reservation date cannot be in the past.");
                    continue;
                }

                return dateStr;
            } catch (DateTimeParseException e) {
                System.out.println(tryAgainMessage);
            }
        }
    }

    // ---------------END---------------
    // ---------------FUNCTIONS FOR PRINTING HEADERS---------------
    public static void printHeader(String header) {
        System.out.println(header);
        System.out.printf(reservationRecordFormat, "Reserve No.", "ClientID", "Client Name", "Reservation Date",
                "Facility Name", "Guests", "Units", "Lunch", "Dinner", "Total", "Paid", "Balance", "Balance Status",
                "Checked-in Status");
    }

    public static void printReservationDetails(String info[]) {
        if (info.length >= 14) {
            System.out.printf(reservationRecordFormat, info[0], info[1], info[2], info[3], info[4], info[5], info[6],
                    info[7], info[8], info[9], info[10], info[11], info[12], info[13]);
        }
    }

    public static void printFacilitiesMenu() {
        System.out.println("------------------ AVAILABLE FACILITIES ------------------");
        for (int i = 0; i < FACILITY_NAMES.length; i++) {
            System.out.printf("[%d] %-12s - P%.2f/unit  (max %d pax)%n", i + 1, FACILITY_NAMES[i], FACILITY_PRICES[i],
                    FACILITY_MAX_PAX[i]);
        }
    }
    // ---------------END---------------

    // ---------------FUNCTIONS FOR CALCULATIONS ON RESERVATION---------------
    public static double calculateExtraPersonCharge(int numOfGuests, int maxPax) {
        if (numOfGuests > maxPax) {
            int extraPeople = numOfGuests - maxPax;
            return extraPeople * 500.00;
        }
        return 0.00;
    }

    public static double calculateTotalReservationCost(double roomCost, double extraPeopleCost, double mealCost) {
        return roomCost + extraPeopleCost + mealCost;
    }

    public static double calculateMealCost(char availedLunch, char availedDinner, int numOfGuests) {
        double mealCost = 0.00;
        if (availedLunch == 'y') {
            mealCost += 250.00 * numOfGuests;
        }
        if (availedDinner == 'y') {
            mealCost += 350.00 * numOfGuests;
        }

        return mealCost;
    }
    // ---------------END---------------
}
