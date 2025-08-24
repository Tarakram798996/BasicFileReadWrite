# 📂 File Reader & Writer Application (Java)

## 📌 Overview

This is a **menu-driven Java console application** to perform basic file
operations.\
It allows you to: - Create a new file and write data into it. -
Overwrite an existing file. - Append data to an existing file. - Read
the contents of a file.

The application is useful for beginners learning **Java File Handling**
(`FileReader`, `FileWriter`, `BufferedReader`) and **menu-driven console
applications**.

------------------------------------------------------------------------

## 🚀 Features

-   ✅ Create a new `.txt` file and write into it.\
-   ✅ Append text to an existing file without deleting old data.\
-   ✅ Overwrite an existing file (replace old data).\
-   ✅ Read file contents line by line.\
-   ✅ Multi-line writing support (stop writing by typing `exit`).\
-   ✅ Simple interactive console menu.

------------------------------------------------------------------------

## 🛠️ Technologies Used

-   Java SE (Standard Edition)
-   `java.io` package
-   `java.util.Scanner`

------------------------------------------------------------------------

## 📂 Project Structure

    FileReaderWriter.java   # Main Java file containing the application logic
    README.md               # Project documentation

------------------------------------------------------------------------

## ▶️ How to Run

1.  Clone or download this project.\

2.  Open terminal/command prompt inside the project folder.\

3.  Compile the Java file:

    ``` bash
    javac FileReaderWriter.java
    ```

4.  Run the program:

    ``` bash
    java FileReaderWriter
    ```

------------------------------------------------------------------------

## 📖 Usage

### Main Menu:

    -- Welcome to File Reader and Writer Application --

    1. Read a File
    2. Write a File
    Any other number to Exit

### Write Options:

    1. Create a new file
    2. Overwrite an existing file
    3. Append to an existing file

### Example Flow:

    Enter your Option :: 2
    Choose your option: 1
    Enter File Name: notes
    Enter the Text (type 'exit' to stop):
    Hello World
    This is a file handling demo
    exit
    ✅ Write Complete!

------------------------------------------------------------------------

## 📌 Sample Output

If you choose to **read the file** later:

    📖 Reading Data from file - notes.txt

    Hello World
    This is a file handling demo

------------------------------------------------------------------------

## ✨ Future Improvements

-   Auto-detect `.txt` files in the directory instead of manual
    tracking.\
-   Add option to delete files.\
-   Add support for other file formats (CSV, JSON).
