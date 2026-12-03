# **Assignment 3**

## ***Task 3***

* Is there any place where you are already using this pattern, whether intentionally or not? Which design problems did you solve by using it?  
* Is there any place where you can improve your design by using this pattern? Which design problems would you solve by using it? If not, why would your design not be improved by using it?

### *Observer*

After completing Task 2, we made our UML diagram easier to read. When we reviewed it for Task 3, we realised that our design already uses the Observer pattern in two places, even though we hadn’t planned it that way:

1. CarController receives user actions from CarView through the ViewListener interface. When the user uses the Gas button, the CarView reports the information to the CarController, which tells the car to accelerate. By observing what happens in that class, we reduce coupling, since CarView only needs to know the ViewListener interface.  
2. TimerListener receives information every single time Timer starts to tick, and calls CarController.tick(). It then sends information to the car and tells the view to refresh.

By implementing this we solve unnecessary decoupling and keep the code clean and understandable.

Right now there is no other place where the Observer principle would fit well. Both of the classes are the only controller classes and therefore fit the best by being observers. Also, by adding new Listeners we would add unnecessary complexity.

### *Factory method*

We currently are not using the factory method, but there is a perfect place to use it, in CarApplication. Currently Volvo240 and Saab95 are created in CarApplication directly. Instead of rewriting the whole code or adding new files, we could simply introduce a new method outside of the main called CarFactory, which would handle a new car creation by Volvo and Saab. Both VolvoFactory and SaabFactory would implement CarFactory and CarApplication would call createCar(). The results would be sent to addCar().

This would support the Open-Closed Principle. By introducing it, we would avoid changing our logic and simply add a new method to make it more reusable and understandable.

### *Bridge*

Our current design does not use any bridges, although there is a possibility. There exists a possibility to build a bridge between DrawPanel and Car. Right now the only thing that DrawPanel does, is it reads only cars (Volvo240 and Saab95). By creating a bridge, it would allow everyone to be independent and implement changes whenever they want without messing with each other. For example, each panel could use either car images or simple shapes. 

During the exploration and research, it became clearer that such principle implementation would instead of helping and bringing clarity, bring complexity and additional methods and classes that would not be as helpful. That is why we decided to go without implementing a Bridge principle.  
