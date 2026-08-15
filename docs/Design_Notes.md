# Design Notes

## Why ArrayList Instead of Array?

ArrayList was used because it can grow dynamically as data increases. Arrays have a fixed size and are less flexible.

## Where Static Members Were Used

Static members were used in the IdGenerator class to generate unique IDs for Students, Courses, and Enrollments.

## Where Inheritance Was Used

Inheritance was implemented using the Person class as the parent class and Student as the child class.

## Benefits of Inheritance

Inheritance helped reduce code duplication and improved code reusability by keeping common fields inside the Person class.
