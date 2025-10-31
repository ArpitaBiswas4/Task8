# Online Quiz Application - Console Based

A comprehensive console-based quiz application with multiple categories, score tracking, leaderboard, and detailed result analysis.

## Features

- Multiple quiz categories (Java, General Knowledge, Science, Mixed)
- 10-point questions with instant feedback
- Automatic score calculation
- Grade assignment (A+ to F)
- Time tracking for each quiz attempt
- Input validation and error handling

## Installation & Setup

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Terminal/Command Prompt or IDE

### Compilation & Execution

**Using Command Line:**
```bash
# Compile
javac OnlineQuizApp.java

# Run
java OnlineQuizApp
```

**Using VS Code:**
1. Install Java Extension Pack
2. Open project folder
3. Right-click on `OnlineQuizApp.java`
4. Select "Run Java"

**Using IntelliJ IDEA:**
1. Create new Java project
2. Add `OnlineQuizApp.java` to src folder
3. Right-click → Run 'OnlineQuizApp.main()'

**Using Eclipse:**
1. Create new Java project
2. Add file to src folder
3. Right-click → Run As → Java Application

## How to Use

### Application Startup

```
╔════════════════════════════════════════════════╗
║          WELCOME TO ONLINE QUIZ APP            ║
║            Test Your Knowledge!                ║
╚════════════════════════════════════════════════╝

Enter your name: Arpita Biswas

Welcome, Arpita Biswas !

MAIN MENU
1. Start Quiz
2. View Leaderboard
3. View My Quiz History
4. Instructions
0. Exit
```

### 1. Start Quiz

#### Step 1: Select Category
```
SELECT QUIZ CATEGORY
1. Java Programming (10 questions)
2. General Knowledge (8 questions)
3. Science (7 questions)
4. Mixed Quiz (9 questions)
0. Back to Main Menu

Select category: 1
```

#### Step 2: Quiz Introduction
```
STARTING QUIZ: JAVA PROGRAMMING
Total Questions: 10
Instructions:
  • Answer each question by entering the option number (1-4)
  • Each correct answer earns points
  • You cannot skip questions

Press Enter to begin...
```

#### Step 3: Answer Questions
```
----------------------------------------------------------------------
Question 1 of 10 [10 points]
----------------------------------------------------------------------
What is the size of int in Java?

  1. 8 bits
  2. 16 bits
  3. 32 bits
  4. 64 bits

Your answer (1-4): 3

✓ Correct! +10 points

Press Enter for next question...
```

#### Step 4: View Results
```
----------------------------------------------------------------------
                        QUIZ RESULTS
----------------------------------------------------------------------
Player Name       : Arpita Biswas
Quiz Category     : Java Programming
Date & Time       : 27-Oct-2025 16:30:45
Time Taken        : 5 min 23 sec
----------------------------------------------------------------------
Total Questions   : 10
Correct Answers   : 8
Wrong Answers     : 2
Points Earned     : 80/100
Percentage        : 80.00%
Grade             : A
----------------------------------------------------------------------

Do you want to see detailed results? (yes/no): yes
```

#### Step 5: Detailed Results (Optional)
```
----------------------------------------------------------------------
                   DETAILED QUIZ RESULTS
=----------------------------------------------------------------------

Question 1: What is the size of int in Java?
Your Answer    : 32 bits
Correct Answer : 32 bits
Status         : Correct
Points         : 10/10
----------------------------------------------------------------------

Question 2: Which keyword is used for inheritance in Java?
Your Answer    : implements
Correct Answer : extends
Status         : Wrong
Points         : 0/10
----------------------------------------------------------------------
[... continues for all questions ...]
```

### 2. View Leaderboard

```
------------------------------------------------------------------------------------------
                              LEADERBOARD
------------------------------------------------------------------------------------------
Rank  Player               Category             Score      Percentage Grade     
------------------------------------------------------------------------------------------
1     Mili Sen             Java Programming     10/10      100.00%    A+        
2     Arpita Biswas        Java Programming     8/10       80.00%     A         
3     Shreya Roy           General Knowledge    6/8        75.00%     B         
4     Arpita Biswas        Science              4/7        57.14%     D         
------------------------------------------------------------------------------------------
```

### 3. View My Quiz History

```
------------------------------------------------------------------------------------------
                   QUIZ HISTORY FOR: JOHN DOE
------------------------------------------------------------------------------------------
Category   : Java Programming
Date       : 27-Oct-2025 16:30:45
Score      : 8/10
Percentage : 80.00%
Grade      : A
------------------------------------------------------------------------------------------
Category   : Science
Date       : 27-Oct-2025 17:15:22
Score      : 4/7
Percentage : 57.14%
Grade      : D
------------------------------------------------------------------------------------------
```

### 4. Instructions

```
----------------------------------------------------------------------
                    INSTRUCTIONS
----------------------------------------------------------------------
• Select a quiz category to start
• Each question has 4 options
• Enter the number (1-4) of your answer
• Each correct answer earns 10 points
• You cannot skip questions
• Results are shown immediately after quiz
• Your scores are added to the leaderboard
• Grading Scale:
    A+ : 90% and above
    A  : 80-89%
    B  : 70-79%
    C  : 60-69%
    D  : 50-59%
    F  : Below 50%
----------------------------------------------------------------------
```
