## Expected Output (Task 7)
- Java Programming | Base price: 45.0 | Author: John Smith
- Final price: 40.50
- Video Editor | Base price: 80.0 | Licence: Annual
- Final price: 64.00
- Notebook | Base price: 10.0
- Final price: 10.00
- Total: 114.50

## Debugger Observations (Task 4)
- At the first breakpoint item has a declared reference type of Product and a runtime object type of Book
- After stepping over the declared reference type stays Product, but the runtime object type changes to Software

## Reflection Answers
### 1. What is the difference between the reference type and the object type in Product p = new Book(...)?
- Reference type is the data type of the variable pointing to an object (e.g. data type of variable p, Product)
- Object type is the data type of the actual object being created (e.g. data type of new Book(), which is of type Book)

### 2. Why does p.getAuthor() fail to compile when p refers to a Book?
- p is declared with a reference type of Product which does not have the Book method .getAuthor()

### 3. Why does product.calculatePrice() return different results for different products in the same loop?
- Each product subclass has its own discount applied by overriding the .calculatePrice() method
- e.g. 10% discount for books and 5% discount for electronics

### 4. What is the purpose of @Override and how does it help detect mistakes?
- Is used to redefine the behaviour of parent methods, by subclasses
- It can help detect spelling mistakes as if the methods being overrided does not exist in parent class, and error is thrown
- e.g:
@override
calculatePricee()
- will cause an error to be thrown if the parent method implementation is calculatePrice()

### 5. Why did ProductService not need to change when Electronics was introduced?
- The ProductService works with type Product, and since Electronics inherits from Product, polymorphism allows Electronics to be handled as if it were a Product.

# LAB 9
## Reflection Answers
### 1. What is the difference between extends and implements?
- extends is used for class inheritance but implements is used to follow contract defined by an interface

### 2. Why is Invoice not a subclass of Product? Why can both Book and Invoice implement Printable?
- An invoice is not a type of product, it contains information about a transaction, so it would not make sense to model it as a subclass of product
- They can both implement printable because even though they are different objects they share the same behaviour (able to be printed)
- They can both implement the same operation outlined in the printable interface (printing)

### 3. Why does Java reject first.calculatePrice() when first is declared as Printable?
- This is because the declared reference type is Printable which does not define method calculatePrice().
- Only methods defined by the reference type can be called

### 4. How does the loop in DisplayService select the correct method for each object?
- Each object in the collection implements the Printable interface that declares getDisplayText()
- Each class has its own implementation of getDisplayText()
- When the for loop calls getDisplayText(), the implementation belonging to each object is called

### 5. What error did you observe when you removed the interface method from Invoice, and why?
- An error: ie.atu.lab9.Invoice is not abstract and does not override abstract method getDisplayText() in ie.atu.lab9.Printable
- As invoice implements the Printable interface, it must provide its own implementation of the getDisplayText() method
- It is not an abstract class so it MUST provide an implementation

### 6. Why could you add Customer without modifying DisplayService?
- Because it implements the Printable interface that is already used by the DisplayService
- (Polymorphism)