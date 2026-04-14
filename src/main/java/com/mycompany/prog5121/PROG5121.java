/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog5121;

/**
 *
 * @author Student
 */
import java.util.Scanner;
public class PROG5121{ 



static String 
storedusername;
static String 
storedpassword;
    private static int attempts;
  
public static void main(String[] args){ 
Scanner input =
new Scanner(System.in);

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
}




    
    
    
    


