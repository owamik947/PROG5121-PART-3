 
 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */




/**
 *
 * @author Student
 */
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.ArrayList;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;


public class PROG5121{ 
    static String 
storedusername;
static String 
storedpassword;
    public static int attempts;
  
private static boolean exit;
private static int maxMessages = 0;
private static int Total_messages =0;
private static int messageCounter = 0;
static final JSONArray messageStorage= new JSONArray();
static ArrayList<String> recipientHistory = new ArrayList<>();

static Scanner scanner = new Scanner(System.in);

static JSONArray messagesStorage = new JSONArray();
static JSONArray sentMessages = new JSONArray();
static JSONArray archivedMessages = new JSONArray();
static JSONArray disregardedMessages = new JSONArray();

 
  
        

public static void main(String[] args){ 
Scanner input=new Scanner(System.in);



//USERNAME:

//===========================//username=========================================================================================
System.out.println("Create your username:");
String username = input.nextLine();

if(username.length() <=5 && username.contains("_"))
{ 

System.out.println("Username successfully captured.");
storedusername = username;
System.out.println("Welcome "+ username + " it is great to see you! Please remember your username for registration and login.");}
else{
System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.");}

//==========================================================================================



//PASSWORD:

//========================//password===========================================================================================
System.out.println("Create your password:");
String password=input.nextLine();

if(password.length() >=8 && password.matches(".*[A-Z].*") &&
password.matches(".*[0-9].*") &&
password.matches(".*[!@#$%^&*].*")){
System.out.println("Strong password");
storedpassword=password;
System.out.println("Password successfully captured!Please remember your password for your registration and login.");}
else{
System.out.println("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
System.out.println("Please choose choose a strong password for security purpose");}



//======================================//=======================================================================================


//CELLPHONE NUMBER:

//========================//cellphone Number===========================================================================
System.out.println("Enter your cellphone number(+27 format):");
String cellphone;
String local="";

while(true){
    
cellphone=input.nextLine();

//if user enters +27 format
if(cellphone.startsWith("+27") && cellphone.length() ==12){
local = "0" + cellphone.substring(3);
}
//if user enters local format
else if(cellphone.startsWith("0") && cellphone.length() ==10 ){
local=cellphone;
}
else{
System.out.println("Cellphone number incorrectly formatted or does not contain international code.");
System.out.println("Must be 10 digits(e.g. 06704048861 or +27 format.");
System.out.println("Try again:");
continue;
}
break; //valid number
}

//convert to international format
String international= "+27" + local.substring(1);

//convert to +27 format
System.out.println("Cellphone number successfully added.");
System.out.println("Your number:" + international);

//detect network
String network;
if(local.startsWith("082") 
|| local.startsWith("083") 
||
local.startsWith("084")){
System.out.println("Network: Vodacom");}
else
if(local.startsWith("081") 
|| local.startsWith("060") 
|| 
local.startsWith("061")){
System.out.println("Network: MTN");}
else
if(local.startsWith("072") 
|| local.startsWith("073") 
|| 
local.startsWith("074")){
System.out.println("Network: Cell C");}
else
if(local.startsWith("076") 
|| local.startsWith("078") 
|| 
local.startsWith("067")){
System.out.println("Network: Telkom");}

//==================================================================================================================



//REGISTER:

//=================================REGISTRATION=============================================================================================
System.out.println("\n===REGISTER===");
//----Username Confirmation----
int maxAttempts =3;
int tries =0;
boolean usernameConfirmed = false;

//first username
while(tries < maxAttempts){
System.out.println("Re-enter your created username:");
String confirmusername=input.nextLine();

if(confirmusername.equals(storedusername)){
System.out.println("Username confirmed! You may continue.");
usernameConfirmed=true;
break;
}
else{
tries++;
if(tries< maxAttempts ){
System.out.println("Usernames do not match! Try again.");
}
else{
System.out.println("Too many failed attempts,Registration failed.");
return;//stops program if user fails 3 times
}
}
}

//----password confirmation----
tries=0;
boolean passwordConfirmed = false;

while(tries < maxAttempts){
System.out.println("Re-enter your created password.");
String confirmpassword=input.nextLine();
if (confirmpassword.equals(storedpassword)){
System.out.println("Password confirmed!You may continue.");
passwordConfirmed=true;
break;
}else{
tries++;
if(tries < maxAttempts){
System.out.println("Passwords do not match!Try again. ");
}else{
System.out.println("Too many failed attempts!Registration failed.");
return;
       }
    }
}

//title
System.out.println("Enter your first name:");
String firstname= input.nextLine();
System.out.println("Enter your last name:");
String lastname= input.nextLine();
String title="";
boolean validTitle=false;
while(!validTitle){
System.out.println("Select Title Number:");
System.out.println("1. Mr");
System.out.println("2. mr");
System.out.println("3. Mrs");
System.out.println("4. Miss");
int titleChoice=
Integer.parseInt(input.nextLine());



switch (titleChoice){
case 1: title
="Mr"; validTitle=true;
break;
case 2: title 
="mr"; validTitle=true;
break;
case 3: title
="Mrs"; validTitle=true;
break;
case 4: title
="Miss"; validTitle=true;
break;
default:
System.out.println("Invalid choice! Try again.");
}
}

//Gender
System.out.println("Select Gender Number:");
System.out.println("1. Male");
System.out.println("2. Female");
System.out.println("3. Other");
String genderChoice =
input.nextLine();
String gender=
input.nextLine();




//Date of birth
System.out.print("Enter your Date of Birth(DD/MM/YYYY):");
String dob;
dob = input.nextLine();


//ID number
System.out.println("Enter your ID number:");
String id=
input.nextLine();
if(id.length()!=13){
System.out.println("Invalid ID number length.");
}
//extract dob parts
String day=dob.substring(0,2);
String month=dob.substring(3,5);
String year=dob.substring(8,10);
//format to match id
String formattedDOB= year+month+day;
//extract id parts
String idStart = id.substring(0,6);
//Compare
if(idStart.equals(formattedDOB)){
System.out.println("ID number matches date of birth.");
}
else{
System.out.println("ID number does NOT match your date of birth.");
}

//residence
System.out.println("Enter your country of residence:");
String residence= input.nextLine();




System.out.println("User registered successfully !\n");
System.out.println(" Welcome " + firstname + " " +   lastname);

//======================================================================================================================================



//LOGIN:


//=====================login==============================================================================================

boolean loggedIn=
false;
int loginattempts=0;
while(loginattempts<2 && !loggedIn){
System.out.println("\n====LOGIN====");

System.out.println("Enter your username:");
String loginusername=
input.nextLine();
System.out.println("Enter your password:");
String loginpassword=
input.nextLine();


//checks //LOGINSTAUS
if
(loginusername.equals(storedusername) &&


loginpassword.equals(storedpassword)){
    
System.out.println("  Welcome   "+   firstname  +   lastname   + " Its great to see you again.");
loggedIn=true;
System.out.println("Youre successfully logged in.");
System.out.println("Welcome to QuickChat");
if (!login()){
return;

}
try {
System.out.print("How many mesages do you wish to send?");
maxMessages = Integer.parseInt(scanner.nextLine());
} catch (NumberFormatException e){
System.out.println("Invalid input, exitong programme");
return;
}
while(!exit) {

System.out.println("\nSelect an Option");
System.out.println("1. Send Message");
System.out.println("2. Show recently sent Messages");
System.out.println("3. Show stored Messages");
System.out.println("4. Show disregarded Messages");
System.out.println("6. Show all message Hashes");
System.out.println("7. Show all message IDs");
System.out.println("0. Delete Message");
System.out.println("5. Exit");

System.out.println("Choice: ");

if (Total_messages >= maxMessages) {
    System.out.println("You have reached your message limit.");
}

int choice = Integer.parseInt(scanner.nextLine());

switch(choice){
    case 1:
  if (Total_messages< maxMessages){
  sendMessage();}
  else{
System.out.println("Maximum Messages Reached. You may not send more.");
  }
  break;
    case 2:
showRecentlySentMessages();

break;
    case 3:

    showArchivedMessages();
    break;
    
    case 4:
showDisregardedMessages();
break;


case 0:
deleteMessage();
break;

case 5:

    exit = true;
    saveMessagesToJSON();
    System.out.println("Goodbye!");
    break;
    
    case 6:
    showAllMessageHashes();
    break;
    
    case 7:
    showAllMessageIDs();
    break;

default:

    System.out.println("Invalid choice.");
}
}
}



else{
loginattempts++;
System.out.println("Failed login.");
//Specif error messages
if
(!loginusername.equals(storedusername) && !loginpassword.equals(storedpassword)){
System.out.println("Both username AND password are incorrect.");
}
else if
(!loginusername.equals(storedusername)){
System.out.println("Username is incorrect.");
}
else if
(!loginpassword.equals(storedpassword)){
System.out.println("Password is incorrect.");

}



if(loginattempts <2) {
System.out.println("Try again.\n");
//LOGINSTATUS
        }
}
}
if(!loggedIn){
System.out.println("You cannot log in.");
System.out.println("You have used all attempts.");}




//==========================================================================================================================================
 

input.close();
}


// =========================================================
// ===================== METHODS ============================
// =========================================================

    // USERNAME CHECK
public static boolean checkusername(String username) {
if (username.length() <= 5 && username.contains("_")){
return true;
} else { return false;
    }
}

// PASSWORD CHECK
public static boolean checkPasswordComplexity(String password) {
if (password.length() >= 8 &&
password.matches(".*[A-Z].*") &&
password.matches(".*[0-9].*") &&
password.matches(".*[!@#$%^&*].*")){
 return true;
} else { return false;
}
}

// SEND MESSAGE 
static void sendMessage() {
 
long messageId = 10000000000L + new Random().nextInt(900000000);
messageCounter++;

System.out.println("Input recipient number (+CCXXXXXXXXXX): ");
String recipient = scanner.nextLine();


recipient = CheckRecipient(recipient);

if (recipient == null) {
    return;
}

// RECIPIENT 
System.out.println("Enter recipient name:");
String recipientName = scanner.nextLine();


int recipientCount = getRecipientMessageCount(recipient);

if(recipientCount > 0){

    System.out.println("This recipient has already received "
            + recipientCount + " message(s).");
}
else{

    System.out.println("This is the first message to this recipient.");
}

recipient = CheckRecipient (recipient);
if (recipient == null) {
return;}

System.out.println("Enter your message (max 250 characters):");
String message = scanner.nextLine();

// Empty message check
    if (message.trim().isEmpty()) {
        System.out.println("Message cannot be empty.");
        return;}
    


// Generate message hash
String[] words = message.trim() .split("\\s+");
String hash = String.format("%02d:%d:%s%s",
Long.valueOf(Long.toString(messageId).substring (0,2)),
messageCounter,
words[0].toUpperCase(),
words.length >1 ? words[words.length -1].toUpperCase() : "");
//message length
if (message.length() > 250) {
System.out.println("Message exceeds 250 characters");
return;
}

System.out.println("\nChoose an option:");
System.out.println("1.Send Message");
System.out.println("2.Show recently sent message");
System.out.println("3.Store message to send later");
System.out.println("0. Delete Message");
System.out.println("4.Show disgegarded messages ");
System.out.println("5.Show stored messages");
System.out.println("6.Exit");
System.out.println("7.Show all message Hashes");
System.out.println("8.Show all message IDs");


int action = Integer.parseInt(scanner.nextLine());
// JSONOBJECT MESSAGES
JSONObject jsonMessage = new JSONObject();
jsonMessage.put("MessageID", messageId);
jsonMessage.put("MessageHash", hash);
jsonMessage.put("Recipient", recipient);
jsonMessage.put("Recipient Name", recipientName);
jsonMessage.put("Message", message);

if(action == 4){

    disregardedMessages.add(jsonMessage);

    System.out.println("Message disregarded and stored.");

    return;
}

if(action == 3){

    archivedMessages.add(jsonMessage);

    System.out.println("MESSAGE SUCCESSFULLY STORED");

    return;
}

if(action == 6){
    return;
}
if(action == 0){

    System.out.println("Message deleted successfully.");

    return;
}

if(action == 8){

    showAllMessageIDs();

    return;
}
sentMessages.add(jsonMessage);
recipientHistory.add(recipient);
Total_messages++;

System.out.println("Messages sent: "
        + getTotalMessages() + "/" + maxMessages);

System.out.println("Messages remaining: "
        + (maxMessages - getTotalMessages()));
System.out.println("\nMESSAGE SUCCESSFULLY SENT");
System.out.println("Message ID:  " + messageId);
System.out.println("Message Hash: " +hash);
System.out.println("Recipient: " +recipient);
System.out.println("Message: " +message);

if(Total_messages == maxMessages){

    System.out.println("\n================================");

    System.out.println("MESSAGE LIMIT REACHED");

    System.out.println("Total messages sent: "
            + getTotalMessages());

    System.out.println("================================");
}
}

//SAVE MESSAGE AFTER WRITTEN
static void saveMessagesToJSON() {
try (FileWriter file = new FileWriter("storedMessages.json")) {
file.write(sentMessages.toJSONString());
file.flush();
System.out.println("Stored messages saved to storedMessages.json");
} catch (IOException e) {
e.printStackTrace();
}
}

// CHECK RECIPIENT
public static String CheckRecipient(String recipient) {
if (recipient == null || !recipient.matches("^\\+\\d{9,12}$")){
System.out.println("Invalid number. Must include country code and <=12 digits.");
return null;
}
return recipient;
}

//RECENTLY SENT MESSAGES
// SHOW SENT MESSAGES (ALPHABETICAL ORDER)
static void showRecentlySentMessages() {
if (sentMessages.isEmpty()) {
        System.out.println("No sent messages found.");
        return;
    }

    // Copy messages into ArrayList for sorting
    ArrayList<JSONObject> sortedMessages = new ArrayList<>();

    for (Object obj : sentMessages) {
        sortedMessages.add((JSONObject) obj);
    }

    // Sort alphabetically by recipient name
    sortedMessages.sort((m1, m2) -> {
        String name1 = m1.get("Recipient Name").toString();
        String name2 = m2.get("Recipient Name").toString();
        return name1.compareToIgnoreCase(name2);
    });

    System.out.println("\n========== SENT MESSAGES ==========");

    for (JSONObject msg : sortedMessages) {

        System.out.println("-----------------------------------");
        System.out.println("Recipient Name : " + msg.get("Recipient Name"));
        System.out.println("Recipient No   : " + msg.get("Recipient"));
        System.out.println("Message ID     : " + msg.get("MessageID"));
        System.out.println("Message Hash   : " + msg.get("MessageHash"));
        System.out.println("Message        : " + msg.get("Message"));
        System.out.println("-----------------------------------");
    }
}
//ARCHIEVED MESSAGES/
// SHOW STORED MESSAGES (ALPHABETICAL ORDER)
static void showArchivedMessages() {

    if (archivedMessages.isEmpty()) {
        System.out.println("No stored messages found.");
        return;
    }

    // Copy messages into ArrayList for sorting
    ArrayList<JSONObject> sortedMessages = new ArrayList<>();

    for (Object obj : archivedMessages) {
        sortedMessages.add((JSONObject) obj);
    }

    // Sort alphabetically by recipient name
    sortedMessages.sort((m1, m2) -> {
        String name1 = m1.get("Recipient Name").toString();
        String name2 = m2.get("Recipient Name").toString();
        return name1.compareToIgnoreCase(name2);
    });

    System.out.println("\n========== STORED MESSAGES ==========");

    for (JSONObject msg : sortedMessages) {

        System.out.println("-----------------------------------");
        System.out.println("Recipient Name : " + msg.get("Recipient Name"));
        System.out.println("Recipient No   : " + msg.get("Recipient"));
        System.out.println("Message ID     : " + msg.get("MessageID"));
        System.out.println("Message Hash   : " + msg.get("MessageHash"));
        System.out.println("Message        : " + msg.get("Message"));
        System.out.println("-----------------------------------");
    }


JSONObject longestMessage = null;
int maxLength = 0;

for (Object obj : archivedMessages) {

    JSONObject msg = (JSONObject) obj;

    String message = msg.get("Message").toString();

    if (message.length() > maxLength) {

        maxLength = message.length();
        longestMessage = msg;
    }


if (longestMessage != null) {

    System.out.println("\n========== LONGEST STORED MESSAGE ==========");
    System.out.println("Recipient Name : " + longestMessage.get("Recipient Name"));
    System.out.println("Recipient No   : " + longestMessage.get("Recipient"));
    System.out.println("Message ID     : " + longestMessage.get("MessageID"));
    System.out.println("Message Hash   : " + longestMessage.get("MessageHash"));
    System.out.println("Message        : " + longestMessage.get("Message"));
    System.out.println("Length         : " + maxLength + " characters");
    System.out.println("============================================");
}
}
}
static void showDisregardedMessages() {

    if (disregardedMessages.isEmpty()) {
        System.out.println("No disregarded messages found.");
        return;
    }

    ArrayList<JSONObject> sortedMessages = new ArrayList<>();

    for (Object obj : disregardedMessages) {
        sortedMessages.add((JSONObject) obj);
    }

    sortedMessages.sort((m1, m2) -> {
        String name1 = m1.get("Recipient Name").toString();
        String name2 = m2.get("Recipient Name").toString();
        return name1.compareToIgnoreCase(name2);
    });

    System.out.println("\n========== DISREGARDED MESSAGES ==========");

    for (JSONObject msg : sortedMessages) {

        System.out.println("-----------------------------------");
        System.out.println("Recipient Name : " + msg.get("Recipient Name"));
        System.out.println("Recipient No   : " + msg.get("Recipient"));
        System.out.println("Message ID     : " + msg.get("MessageID"));
        System.out.println("Message Hash   : " + msg.get("MessageHash"));
        System.out.println("Message        : " + msg.get("Message"));
        System.out.println("-----------------------------------");
    }
}

static void showAllMessageHashes() {

    if (sentMessages.isEmpty() &&
        archivedMessages.isEmpty() &&
        disregardedMessages.isEmpty()) {

        System.out.println("No message hashes found.");
        return;
    }

    System.out.println("\n========== MESSAGE HASH REPORT ==========");

    for (Object obj : sentMessages) {

        JSONObject msg = (JSONObject) obj;

        System.out.println("--------------------------------");
        System.out.println("Recipient : " + msg.get("Recipient Name"));
        System.out.println("Hash      : " + msg.get("MessageHash"));
        System.out.println("Status    : SENT");
    }

    for (Object obj : archivedMessages) {

        JSONObject msg = (JSONObject) obj;

        System.out.println("--------------------------------");
        System.out.println("Recipient : " + msg.get("Recipient Name"));
        System.out.println("Hash      : " + msg.get("MessageHash"));
        System.out.println("Status    : STORED");
    }

    for (Object obj : disregardedMessages) {

        JSONObject msg = (JSONObject) obj;

        System.out.println("--------------------------------");
        System.out.println("Recipient : " + msg.get("Recipient Name"));
        System.out.println("Hash      : " + msg.get("MessageHash"));
        System.out.println("Status    : DISREGARDED");
    }
}


static void showAllMessageIDs() {

    if (sentMessages.isEmpty() &&
        archivedMessages.isEmpty() &&
        disregardedMessages.isEmpty()) {

        System.out.println("No message IDs found.");
        return;
    }

    System.out.println("\n========== MESSAGE ID REPORT ==========");

    for (Object obj : sentMessages) {

        JSONObject msg = (JSONObject) obj;

        System.out.println("--------------------------------");
        System.out.println("Recipient : " + msg.get("Recipient Name"));
        System.out.println("Message ID: " + msg.get("MessageID"));
        System.out.println("Status    : SENT");
    }

    for (Object obj : archivedMessages) {

        JSONObject msg = (JSONObject) obj;

        System.out.println("--------------------------------");
        System.out.println("Recipient : " + msg.get("Recipient Name"));
        System.out.println("Message ID: " + msg.get("MessageID"));
        System.out.println("Status    : STORED");
    }

    for (Object obj : disregardedMessages) {

        JSONObject msg = (JSONObject) obj;

        System.out.println("--------------------------------");
        System.out.println("Recipient : " + msg.get("Recipient Name"));
        System.out.println("Message ID: " + msg.get("MessageID"));
        System.out.println("Status    : DISREGARDED");
    }
}
//DELETE MESSAGE 
static void deleteMessage() {

    System.out.println("Enter Message ID to delete:");

    String deleteId = scanner.nextLine();

    boolean found = false;

    for(int i = 0; i < sentMessages.size(); i++) {

        JSONObject msg = (JSONObject) sentMessages.get(i);

        if(msg.get("MessageID").toString().equals(deleteId)) {

            sentMessages.remove(i);

            System.out.println("Message deleted.");

            found = true;

            break;
        }
    }

    if(!found){

        System.out.println("Message ID not found.");
    }
}


//TOTAL MESSAGE METHOD
public static int getTotalMessages() {

    return Total_messages;
}

public static int getRecipientMessageCount(String recipient){

    int count = 0;

    for(String number : recipientHistory){

        if(number.equals(recipient)){

            count++;
        }
    }

    return count;
}



// CELLPHONE CHECK
public static boolean checkCellphoneNumber(String cellphone) {
if (cellphone.startsWith("+27") && cellphone.length() == 12) return true;
if (cellphone.startsWith("0") && cellphone.length() == 10) return true;
return false;
}

    // REGISTER USER
public static String registerUser(Scanner input) {

int attempts = 0;

// Username confirmation
while (attempts < 3) {
System.out.println("Re-enter your username:");
String confirmUsername = input.nextLine();

if (confirmUsername.equals(storedusername)) {
                
System.out.println("Username confirmed.");
break;
} else {
attempts++;
System.out.println("Usernames do not match.");
            }
        }

        if (attempts == 3) {
            return "Registration failed: Username mismatch.";
        }

        // Password confirmation
attempts = 0;
boolean passwordConfirmed= false;
while (attempts < 3) {
            System.out.println("Re-enter your password:");
            String confirm = input.nextLine();

            if (confirm.equals(storedpassword)) {
                System.out.println("Password confirmed.You may continue");
                break;
            } else {
                attempts++;
                System.out.println("Passwords do not match.");
                if(attempts < 3){
                System.out.println("Try again.");
                }
            }
        }
//REGISTRATION STOPS IT FAILED
        if (!passwordConfirmed) {
            return "Registration failed: Password mismatch.";
        }

        // Personal Details
        System.out.println("Enter your first name:");
        String firstname = input.nextLine();

        System.out.println("Enter your last name:");
        String lastname = input.nextLine();

        // Title
        String title = "";
        boolean validTitle=false;
        while (!validTitle) {
            
            System.out.println("1. Mr\n2. Mrs\n3. Miss\n4. Other");
            int choice = Integer.parseInt(input.nextLine());
switch(choice){
    case 1: title= "Mr"; validTitle = true; break; 
    case 2: title= "mr"; validTitle = true; break; 
    case 3: title= "Mrs";validTitle = true; break; 
    case 4: title= "Miss";validTitle = true; break; 
    default:System.out.println("Invalid choice.");
        }
        }
        // Gender
        String gender = "";
        while (true) {
            
            System.out.println("1. Male\n2. Female\n3. Other");
            int choice = Integer.parseInt(input.nextLine());

            if (choice == 1) { gender = "Male"; break; }
            else if (choice == 2) { gender = "Female"; break; }
            else if (choice == 3) { gender = "Other"; break; }
            else System.out.println("Invalid choice.");
        }

        // DOB
       
        
System.out.println("Enter DOB (DD/MM/YYYY):");
String dob =input.nextLine();
            //ID
System.out.println("Enter ID number:");
            String id = input.nextLine();
//CHECK DOB VS ID
            if (id.length()==13){
             String formattedDOB =dob.substring(8,10)+dob.substring(3,5)+dob.substring(0,2);
            String idStart = id.substring(0,6);
            
            
            if(idStart.equals(formattedDOB)){
            System.out.println("ID matches DOB");
            } else{
            System.out.println("ID does NOT match DOB");
            }
        }

       
        // Residence
        System.out.println("Enter your country of residence:");
        String residence = input.nextLine();

        return "Registration successful!";
    }

    // 5️⃣ LOGIN USER
    public static boolean loginUser(Scanner input) {

        int loginattempts = 0;

        while (attempts < 3) {

            System.out.println("\n=== LOGIN ===");
            System.out.println("Enter username:");
            String username = input.nextLine();

            System.out.println("Enter password:");
            String password = input.nextLine();

            if (username.equals(storedusername) &&
                password.equals(storedpassword)) {
                return true;
            } else {
                loginattempts++;
                System.out.println("Login failed.");

                if (!username.equals(storedusername) &&
                    !password.equals(storedpassword)) {
                    System.out.println("Both username and password incorrect.");
                } else if (!username.equals(storedusername)) {
                    System.out.println("Username incorrect.");
                } else {
                    System.out.println("Password incorrect.");
                }
            }
        }

        return false;
    }

    // 6️⃣ LOGIN STATUS MESSAGE
    public static String returnLoginStatus(boolean status) {
        if (status) {
            return " Welcome!You are successfully logged in.";
        } else {
            return ("Login failed. Too many attempts.");}
    }

    private static boolean login() {
    return true;
}
}

    





    
    
    
    


