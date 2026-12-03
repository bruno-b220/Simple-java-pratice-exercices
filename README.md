# Java OOP Practice Exercises

A small collection of classic Object-Oriented Programming (OOP) exercises adapted from university coursework (such as IC-Unicamp and IFBA).

### Altered and generate by AI.

## Exercises

### 1. `Date` Class — Validation & Object Cloning

A classic warm-up for managing internal state, validating inputs right at instantiation, and creating defensive copies.

* **Attributes:** `day`, `month`, `year` (all `private` `int`).

* **Constructor:** Accepts `day`, `month`, and `year`. It should check whether the date actually exists (accounting for leap years in February and valid day ranges for each month). If the date is invalid, fall back to a default of `01/01/0001`.

* **Methods:**

  * `getDay()`, `getMonth()`, `getYear()`, and `getMonthName()` (returns `"January"`, `"February"`, etc.).

  * `isLeapYear()` — returns `true` if the year is a leap year, `false` otherwise.

  * `compare(Date otherDate)` — returns `0` if both dates match, `1` if the current date is later than `otherDate`, and `-1` if it is earlier.

  * `clone()` — creates and returns a brand-new `Date` instance with the exact same values.

### 2. `Flight` Seat Manager — Object Composition

Builds directly on the previous exercise by introducing **composition** (a `Flight` *has a* `Date`) while hiding internal array indexing from the caller.

* **Attributes:** `flightNumber` (`String` or `int`), `date` (`Date`), and an internal structure tracking **100 seats** (numbered `1` through `100` for the outside world).

* **Constructor:** Takes `flightNumber` and `date` (`Date`), initializing all seats as available.

* **Methods:**

  * `nextAvailableSeat()` — returns the number of the first free seat, or `-1` if the flight is full.

  * `isOccupied(int seatNumber)` — returns `true` if the seat is taken, `false` if it's free.

  * `bookSeat(int seatNumber)` — marks the seat as occupied and returns `true` if it was available; returns `false` without changing state if the seat is already taken or out of bounds.

  * `availableSeatsCount()` — returns how many open seats are left.

  * `getFlightNumber()`, `getDate()`, and `clone()`.

### 3. `Circle` in 2D Space — Constructor Chaining

Focuses on **constructor overloading**, delegating initialization with `this(...)`, and enforcing domain invariants.

* **Attributes:** `radius` (`double`) and coordinates `x`, `y` (`double` — feel free to extract a small `Point2D` class if you want extra practice with composition).

* **Constructors:**

  * Takes `radius`, `x`, and `y` (if `radius` is negative, clamp it to `0`).

  * Takes only `radius` and places the circle at the origin `(0.0, 0.0)` by calling `this(...)`.

* **Methods:**

  * `getRadius()` and `setRadius(double newRadius)` (keeping the non-negative rule intact).

  * `inflate(double amount)` and `deflate(double amount)` — increases or decreases the radius, ensuring it never drops below `0`.

  * `move(double dx, double dy)` — shifts the circle's center by adding `dx` and `dy` to its current coordinates.

  * `area()` — calculates and returns the area ($\pi \cdot r^2$).

### 4. `Person` Family Tree — Self-Referential Classes

Explores how objects can hold references to **other instances of the same class** (`father` and `mother`), null-safe comparisons, and simple recursion.

* **Attributes:** `name` (`String`), `father` (`Person`), and `mother` (`Person`).

* **Constructors:**

  * Takes `name`, `father`, and `mother`.

  * Takes only `name`, setting both `father` and `mother` to `null`.

* **Methods:**

  * `isSamePerson(Person other)` — returns `true` if both have the same name and the same mother (watch out for `NullPointerException` when parents are unknown).

  * `isSibling(Person other)` — returns `true` if they are different people who share at least one parent.

  * `isAncestor(Person candidate)` — returns `true` if `candidate` is a parent, grandparent, or any earlier ancestor in the lineage.

### 5. `ShoppingCart` & `CartItem` — Collaborating Classes *(Extra)*

Brings everything together by modeling a real-world relationship where a container class manages a collection of item objects and encapsulates business rules.

* **Classes:**

  * `Product`: `id`, `name`, and `unitPrice` (validated so price cannot be negative).

  * `CartItem`: holds a `Product` and a `quantity` (must be at least `1`), with a `subtotal()` method.

  * `ShoppingCart`: manages an internal list of `CartItem` objects.

* **Methods on `ShoppingCart`:**

  * `addItem(Product product, int quantity)` — adds a new item to the cart, or increases the quantity if that product is already in the cart.

  * `removeItem(String productId)` — removes the matching item from the cart and returns `true` if found.

  * `getTotal()` — sums the subtotals of all items in the cart.

  * `applyDiscount(double percentage)` — calculates the total with a valid discount (`0%` to `100%`) without mutating the underlying product prices.

## Ground Rules & Tips

* **Keep domain classes silent:** Avoid putting `System.out.println` inside business methods like `bookSeat()` or `compare()`. Return meaningful values (`boolean`, numbers, objects) and handle console output in your `Main` class or via `toString()`.

* **Watch out for reference leaks:** In methods like `Flight.getDate()`, returning `this.date` directly lets external code mutate your flight's internal date. Returning `this.date.clone()` keeps your object's state safe.

* **Package structure:** Group related classes cleanly (e.g., `com.exercises.flight`, `com.exercises.geometry`) so your repository mirrors real-world Java projects.