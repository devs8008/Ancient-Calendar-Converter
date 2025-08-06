<!DOCTYPE html>
<html>
<body>

<h1>Java Roman Calendar Converter</h1>

<p><strong>Description:</strong></p>
<p>This Java program allows the user to input a Gregorian date and converts it into:</p>
<ul>
    <li>Julian Calendar (approximate)</li>
    <li>Romulus Calendar (original 10-month calendar of Rome)</li>
    <li>Numa Calendar (12-month lunar calendar used after Romulus)</li>
</ul>

<p><strong>Features:</strong></p>
<ul>
    <li>Accepts any valid date input (e.g., 1102-02-21)</li>
    <li>Simulates ancient Roman calendars for educational or historical interest</li>
    <li>Approximates the Julian calendar by subtracting 13 days</li>
</ul>

<p><strong>Usage:</strong></p>
<pre>
javac Main.java
java Main
</pre>

<p><strong>Example Input:</strong></p>
<pre>
Enter a date (YYYY-MM-DD): 1102-02-21
</pre>

<p><strong>Sample Output:</strong></p>
<pre>
Your date in:
Gregorian Calendar: 1102-02-21
Julian Calendar (approx): 1102-02-08
Romulus Calendar: 21 Martius, Year 1855 AUC
Numa Calendar: 21 Februarius, Year 1855 AUC
</pre>

<p><strong>Calendar Details:</strong></p>
<ul>
    <li><strong>Julian:</strong> Subtracts 13 days from the Gregorian date to approximate pre-reform Julian time.</li>
    <li><strong>Romulus:</strong> Original Roman calendar with 10 months (Martius to December), 304 days. Winter (~60 days) was "monthless".</li>
    <li><strong>Numa:</strong> Reformed calendar with 12 lunar months (~355 days), including Ianuarius and Februarius. Days beyond 355 are assumed to be part of an intercalary period called Mercedonius.</li>
</ul>

<p><strong>Note:</strong></p>
<p>This program is based on historical approximations and does not account for all real-world leap years, calendar reforms, or the actual political manipulations of intercalary months.</p>

<p><strong>Author:</strong> Dev Saini</p>

</body>
</html>


