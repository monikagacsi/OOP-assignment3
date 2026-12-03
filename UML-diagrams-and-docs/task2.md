# Task 2 - MVC

- **Model:** `Car`, `Saab95`, `Volvo240`, `Direction`. State and rules of the cars; no Swing.
- **View:** `CarView`, `DrawPanel`. Draws the cars and reports user actions; no state of its own, no decisions.
- **Controller:** `CarController`, with `TimerListener` as the clock. Turns input and ticks into model calls; thin.
- **Application:** `CarApplication`. Only wires things together.

## What is better now compared to Assignment2?
- `CarView` and `CarController` now meet only through the `Movable` and `Turbo` interfaces
- Image loading moved out of `CarView` into `ImageLoader`; `DrawPanel` only draws.
- The timer moved out of `CarView` into `TimerListener`
- `Direction`  enum was moved out from `Car`
- `CarApplication` only creates the objects and starts the timer

## What can be still improved to have MVC?
- `CarController.checkBoundary` it should might be in `Car`
- `DrawPanel` keeps its own `carPoints`, which `TimerListener` copies from `Car` every tick -> view should be handed the cars and draw them
- **`TimerListener` does more than tick.** It advances the model, copies positions into the view (rounding, `refresh()`), and knows `CarController`, `CarView` and `Car`. It should only call `controller.tick()`
- listeners call `movable.gas(gasAmount / 100.0)`: the view converts the scale and calls the controller directly -> it t should just get the values, and the `CarController` should convert the numbers
- new interface `ViewListener`, that `Carcontroller` can implement to convert gas, turbocheck, tick etc.
- `CarView` should only send the raw values to `ViewListener`
- `TimerListener` only  calls `controller.tick()`
- `DrawPanel` draws the cars ; uses images by model name via `ImageLoader`; no positions of its own
- `CarApplication` Creates cars, controller, view and timer; passes the view size eg. `view.setListener(controller)` maybe


