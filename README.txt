Welcome to the Food Truck! When you run the program, there will be 2 distinct menus, the customer interface on the top and the admin interface on the bottom. 
For the customer, just click the "purchas" button for any items you want to buy and to make the final purchase, click the purchase button to the right.
For the admin, you can restock each shelf in 3 intervals: 1, 5, or 10. Drinks have a max storage of 16 and grilled cheese have a max of 32.
You can also see the number of each item sold to the right, and the total revenue from the customers at the right.
Enjoy!

To make sure nothing goes wrong, make sure styles.css, the Controller file, the App file, and the fxml file all stay in one folder called "app"
To compile and run the program, enter the first line, then the second:
javac --module-path ./lib --add-modules javafx.controls,javafx.fxml src/app/*.java
java --module-path ./lib --add-modules javafx.controls,javafx.fxml "-Djava.library.path=./lib/bin" -cp src app.App