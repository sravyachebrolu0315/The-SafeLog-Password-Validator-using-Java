# The-SafeLog-Password-Validator-using-Java

<h3>Business Case:</h3>
<p>A cybersecurity firm needs a tool for their "Employee Portal" that forces employees to create strong passwords. Standard "if-else" isn't enough; they need a modular approach.</p>

<h3>Problem Statement:</h3>
<p>Build a Password Strength Checker that validates a string against corporate security policies and provides specific feedback on why a password failed.</p>

<h3>Student Tasks:</h3>
<ul>
  <li>
    <b>The Policy:</b> The password must be:
    <ul>
    <li> At least 8 characters long.</li>
    <li> Contain at least one Uppercase letter.</li>
    <li>Contain at least one Digit (0-9).</li>
    </ul> 
  </li>
  <li> <b>Looping Logic:</b> Use a for loop to iterate through the string and Character.isUpperCase() / Character.isDigit() to check requirements.    </li>
  <li><b>Feedback System:</b> Instead of just saying "Invalid," the program should print specifically: "Missing a digit" or "Too short."</li>
  <li><b>Retry Mechanism:</b> Use a while loop to keep asking the user for a password until they enter a valid one.</li>
</ul>

<h3>Deliverable: </h3>
<p>A single PasswordValidator.java file that demonstrates string manipulation and loop control.</p>
