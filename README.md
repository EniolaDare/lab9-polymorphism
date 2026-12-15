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
