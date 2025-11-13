ELASTICSEARCH – Comprehensive User Guide (Alternative Version)
1. Overview
ELASTICSEARCH is a Java-based GUI tool for efficiently searching keywords across multiple .txt files in a selected folder. It helps users quickly identify which files contain relevant information, showing results in a table format with file name, line number, and content. Users can also export results to ketqua.txt for documentation or further analysis.
It is particularly suitable for:
•	IT administrators managing server logs or event files.
•	Researchers analyzing multiple text documents.
•	Professionals needing to locate specific terms in large file collections.
________________________________________
2. Key Features
1.	Search Keywords: Enter a word or phrase to scan multiple .txt files.
2.	Folder Selection: Specify the directory containing the text files.
3.	Whole Word Option: Match only complete words if selected.
4.	Case Sensitivity Option: Distinguish between uppercase and lowercase letters.
5.	Results Table: Displays:
o	File Name
o	Line Number
o	Line Content
6.	Export Results: Save search output to ketqua.txt with a readable table layout.
7.	UTF-8 Support: Handles files with multilingual text including Vietnamese or other non-English characters.
________________________________________
3. How to Use ELASTICSEARCH – Step-by-Step
Step 1: Launch
•	Open ELASTICSEARCH.java in your Java IDE and run the program.
•	The GUI window will appear, including text fields for input, checkboxes for options, buttons for actions, and a table to display results.
Step 2: Configure Search
1.	Keyword: Type the word or phrase you want to find.
2.	Directory: Enter the path to the folder containing .txt files.
3.	Whole Word Search: Check to match exact words only.
4.	Case Sensitive: Check to enforce case distinction in searches.
________________________________________
Step 3: Execute Search
•	Click “Search”.
•	The program scans all .txt files in the specified folder.
•	Matching lines are added immediately to the table, showing:
o	File Name
o	Line Number
o	Line Content
Tip: For large folders, results appear progressively as the program scans files.
________________________________________
Step 4: Export Results
•	Click “Export to File” to create ketqua.txt.
•	The file contains a table with all matches for easy reference:
File Name                 | Line Number | Line Content
----------------------------------------------------------
log1.txt                  | 15          | User admin logged in successfully
log3.txt                  | 207         | Login by user99 detected
________________________________________
Step 5: Review and Use
•	Review matches in the GUI table.
•	Open ketqua.txt for permanent records or further analysis in a text editor or Excel.
________________________________________
4. Example Scenario
Suppose you have a folder D:\ServerLogs containing three log files:
•	log1.txt
Server started at 08:00
User admin logged in successfully
Database backup completed
•	log2.txt
Login attempt by user99 failed
Server CPU usage high
•	log3.txt
Login by user99 detected
System maintenance scheduled
Search Parameters:
•	Keyword: login
•	Whole Word: Checked
•	Case Sensitive: Unchecked
Result in GUI Table:
File Name	Line Number	Line Content
log2.txt	1	Login attempt by user99 failed
log3.txt	1	Login by user99 detected
Exported ketqua.txt:
File Name                 | Line Number | Line Content
----------------------------------------------------------
log2.txt                  | 1           | Login attempt by user99 failed
log3.txt                  | 1           | Login by user99 detected
________________________________________
5. Tips and Notes
•	Ensure the folder path exists and contains .txt files.
•	For large datasets, allow a few seconds for the search to complete.
•	Whole-word search matches only exact words separated by non-alphanumeric characters.
•	UTF-8 support ensures correct display of multilingual text.
•	ELASTICSEARCH provides a fast and organized way to locate specific content across multiple files.

6.Here is my demo video: https://youtu.be/H3RXfY2xv34
