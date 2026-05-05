HOW TO USE:
1. Ensure you have the Java Runtime Environment (JRE) installed. The current code is tested on openjdk 26.0.1
2. Open Command Prompt (CMD).
3. Navigate to the directory containing 'LineCounter.java'.
4. Compile the application:
   javac LineCounter.java
5. Run the application using an absolute path to the target image:
   java LineCounter C:\path\to\your\image.jpg

BEHAVIOR & CONSTRAINTS:
- The application requires exactly one argument (the absolute file path). If anything else, application will throw an error
- If the path is invalid or the file is corrupted, a clear error message will 
- Image should be jpg