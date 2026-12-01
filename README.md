# OOP-assignment3

### **Task 1: Refactoring**
Implement the design changes you identified in the final task of Assignment 2. (But feel free to skip parts of it if it's not obvious how to implement them, or if they conflict with tasks 2-4; you may want to read ahead at this point).

### **Task 2: Model-View-Controller**
The user interface you were given in Assignment 2 was an attempt to implement the Model-View-Controller Pattern, but where the partition between model, view, controller and application wasn't well considered. To speak plainly, it was garbage.
Which deviations from the MVC ideal can you identify in the original user interface? What should should have been smarter, dumber or thinner?
Which of these deviations did your new design in Assignment 2 address? Which did they not address?
Formulate a new design that is an improvement with respect to MVC, and update your UML diagram to reflect these changes.

### **Task 3: More design patterns**
Observer, Factory (Method), Bridge. For each of these design patterns, answer the following questions:
Is there any place where you are already using this pattern, whether intentionally or not? Which deisng problems did you solve by using it?
Is there any place where you can improve your design by using this pattern? Which design problems would you solve by using it? If not, why would your design not be improved by using it?
Update your design and UML diagram with the improvements you've identified.

### **Task 4: Refactoring again**
Finally, implement the design changes you have identified in the previous tasks.

### **Task 5: Extend the user interface**
Implement functionality to add and remove cars from the GUI. (Can you implement this without changing existing code?)
Create buttons for  "Add car" and "Remove car" with the following functionality:
"Add car" should either generate a random car or a given car.
"Remove car" should remove one car; decide for yourself which one 
If there are no cars, "Remove car" should have no effect, and if there are 10 cars, "Add car" should have no effect. (You can choose another number than 10 if you prefer, so long as there is a limit.)
