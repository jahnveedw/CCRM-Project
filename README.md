# CCRM - Campus Course & Records Manager (Final Skeleton)

This is a clean, fixed Java SE console project with proper package structure and GPA/transcript functionality.

## Project Structure
```
project/
 └─ src/
    └─ edu/
       └─ ccrm/
          ├─ cli/
          ├─ domain/
          ├─ service/
          └─ io/
```

## How to compile & run
```bash
# Navigate to project root
cd "path/to/ccrm vityarthi"

#Compile all classes
javac -d out $(find src -name "*.java")
java -cp out edu.ccrm.cli.Main
```

VS Code users: add `.vscode/settings.json` with:
```json
{
  "java.project.sourcePaths": ["src"]
}
```
CCRM - Campus Course & Records Manager
A comprehensive Java SE console application for managing student records, courses, enrollments, and transcripts with advanced file operations and modern Java features.
Project Overview
The Campus Course & Records Manager (CCRM) is a console-based Java application that demonstrates advanced Java programming concepts while providing practical functionality for academic institutions to manage:

Student records and profiles
Course catalogs and management
Student enrollments and grades
Transcript generation with GPA calculations
File import/export operations (CSV)
Data backup and archival systems

# The History of Java
1995: Sun Microsystems releases Java 1.0. The most important promise: "Write Once, Run Anywhere" (WORA) on the Java Virtual Machine (JVM).
1997: Java 1.1 adds significant features such as the Abstract Window Toolkit (AWT) event model, JavaBeans, Inner Classes, and JDBC support for database access.
2004: J2SE 5.0 (Java 5) is a landmark release. Some of the major additions are:
Generics (type-safe collections)
Annotations (metadata)
Autoboxing/Unboxing
Enums
Improved for-loop (for-each)

2014: Java SE 8 (LTS) represents a revolutionary change, making functional programming mainstream with:
Lambdas and the Stream API
The java.time package (a new date and time API)
2017: Java SE 9 adds the Java Platform Module System (JPMS) to assist in developing more scalable and maintainable programs.
2018: Java SE 11 (LTS) is the subsequent Long-Term Support release following 8. It becomes the new industry standard with:
The var keyword for local variable type inference.
HTTP Client API (standardized).
2021-2023: New 6-Month Release Cadence continues, with major features added steadily:
Java 17 (LTS, 2021): Sealed Classes and Pattern Matching for switch (preview).
Java 21 (LTS, 2023): Virtual Threads (Project Loom) and Pattern Matching for switch made final, a huge advance for concurrent programming.

# Java Architecture: JDK, JRE, JVM
JVM : It is a program that executes Java Bytecode and it is platform dependent(different JVMs for Windows , Linus , etc)but bytecode is platform independent.
Role of JVM :
It converts bytecode (.class files) into machine code specific to the host OS/CPU.
And handles memory management , garbage collection , security and runtime checks .

JRE (Java Runtime Environment):
It is package of tools & libraries required to run Java applications.
It contains JVM , core java class libraries and supporting files (like property files , security policies)
Role of JRE:
It provides the environment in which java programs run but with no development tools

JDK (Java Development Kit): 
It is a superset of JRE with extra tools for developing Java programs and it contains everything in the JRE (JVM + libraries) and Development tools (javac compiler, javadoc, jar, debugger, etc.)
Role of JDK:
It is used by developers to write, compile, debug, and package Java programs.

# Differentiate Java ME vs Java SE vs Java EE
Java SE (Standard Edition): The core engine. It's the fundamental Java platform to run applications on desktops and servers. Everything is built on top of it.
Java EE (Enterprise Edition): SE plus a powerful toolkit. It's built on top of SE and adds a massive set of libraries and APIs for building large-scale, distributed, and secure business applications (e.g., for banks, e-commerce).
Java ME (Micro Edition): A scaled-down version of the engine. It's a stripped-down version of Java for small, resource-constrained devices like old feature phones, embedded systems, and sensors.

### Verify Installation
```cmd
java -version
javac -version
![Java Version Verification](Screen shots/image.jpg)

### Program Screenshots
### Application Menu
![Program Menu](Screen shots/program-menu.jpg)
### Student Management
![Adding Student](Screen shots/adding-student.jpg)
![Student List](Screen shots/student-list.jpg)
### Course Management
![Adding Course](Screen shots/adding-course.jpg)