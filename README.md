Career Planner & Resume Builder - Java Implementation

FILES:
- Goal.java: Defines Goal class with description, deadline, status, progress
- Skill.java: Defines Skill class with name, proficiency level, evidence, context  
- CareerPlanner.java: Main application with CLI interface and file operations

COMPILATION:
javac *.java

EXECUTION:
java CareerPlanner

FEATURES:
- Set personal information (name, email, phone)
- Add/view/update/delete career goals and skills
- Save/load data to/from text files
- Generate formatted resume and career progress reports
- Input validation for all user entries
- CLI-based menu system with 14 options

FILE STORAGE:
- career_plan.txt: Saves all goals, skills, personal info
- resume.txt: Generated resume output
- career_report.txt: Detailed progress report

USAGE:
Run the program and follow menu prompts. All data persists between sessions when saved to file.
