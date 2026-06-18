TestLang++ Assignment Setup and Running Instructions 📜
=====================================================

This document provides detailed instructions for setting up and running the TestLang++ assignment.

Step 1: Run the Backend 🚀
------------------------
To start the Spring Boot backend, run the following command:

tools\apache-maven-3.9.9\bin\mvn.cmd -f backend\pom.xml spring-boot:run

This will start the backend application on a random port (not 8080), which is used by the tests to perform API calls.

Step 2: Generate Parser and Lexer 🔧
---------------------------------
You need to generate the CUP parser and JFlex lexer based on the provided .cup and .jflex files.

1. Generate the CUP Parser:
   java -cp "tools\java-cup-11b.jar;." java_cup.Main -parser parser -symbols sym parser.cup

2. Generate the JFlex Lexer:
   java -cp "D:\Campus\assignmentpp\TestLang++\tools\jflex-1.8.2.jar;D:\Campus\assignmentpp\TestLang++\tools\java-cup-11b-runtime.jar" jflex.Main lexer.jflex

Step 3: Compile the Generator ⚙️
-----------------------------
After generating the parser and lexer, compile the TestLang++ generator and other Java files:

javac -cp ".;tools\java-cup-11b-runtime.jar" Lexer.java parser.java sym.java TestLangCompiler.java

Step 4: Generate Tests from DSL 📝
-------------------------------
To generate tests from a TestLang++ DSL file (e.g., example.test), run the following command:

java -cp ".;tools\java-cup-11b-runtime.jar" TestLangCompiler testcases\example.test

This will generate a GeneratedTests.java file, which contains the compiled tests.

Step 5: Run the Generated Test Class 🏃‍♂️
------------------------------------
To run the generated test class (e.g., GeneratedTests), use the following Maven command:

Set-Content backend\src\test\java\com\example\backend\GeneratedTests.java ("package com.example.backend;`r`n" + (Get-Content -Raw GeneratedTests.java));
tools\apache-maven-3.9.9\bin\mvn.cmd -f backend\pom.xml -Dtest=GeneratedTests test

This command will run the GeneratedTests class using JUnit and Spring Boot.

Step 6: Run Specific Test Cases 🎯
-------------------------------
To run individual test cases, follow these steps for each test.

Example 1: Run `search.test` 🔍
-------------------------
java -cp ".;tools\java-cup-11b-runtime.jar" TestLangCompiler testcases\search.test
Set-Content backend\src\test\java\com\example\backend\GeneratedTests.java ("package com.example.backend;`r`n" + (Get-Content -Raw GeneratedTests.java))
tools\apache-maven-3.9.9\bin\mvn.cmd -f backend\pom.xml -Dtest=GeneratedTests test

Example 2: Run `update_user.test` 🆙
------------------------------
java -cp ".;tools\java-cup-11b-runtime.jar" TestLangCompiler testcases\update_user.test
Set-Content backend\src\test\java\com\example\backend\GeneratedTests.java ("package com.example.backend;`r`n" + (Get-Content -Raw GeneratedTests.java))
tools\apache-maven-3.9.9\bin\mvn.cmd -f backend\pom.xml -Dtest=GeneratedTests test

Example 3: Run `example.test` 🆙
------------------------------
java -cp ".;tools\java-cup-11b-runtime.jar" TestLangCompiler testcases\example.test
Set-Content backend\src\test\java\com\example\backend\GeneratedTests.java ("package com.example.backend;`r`n" + (Get-Content -Raw GeneratedTests.java))
tools\apache-maven-3.9.9\bin\mvn.cmd -f backend\pom.xml -Dtest=GeneratedTests test


Example 4: Run `missing_semicolon.test` ❌
-----------------------------------
java -cp ".;tools\java-cup-11b-runtime.jar" TestLangCompiler testcases\missing_semicolon.test; Set-Content backend\src\test\java\com\example\backend\GeneratedTests.java ("package com.example.backend;`r`n" + (Get-Content -Raw GeneratedTests.java)); tools\apache-maven-3.9.9\bin\mvn.cmd -f backend\pom.xml -Dtest=GeneratedTests test

