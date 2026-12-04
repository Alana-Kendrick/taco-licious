# TACO-licious POS Application
A point of sale application for TACO-licious, a custom taco shop, to automate their order process.


## Description of the Project

The TACO-licious POS application was created in order to streamline the restaurant's order handling and recordkeeping 
flow to keep up with its growth and expansion. The app allows the employees to take orders and keep track of them without
having to take the extra time to calculate totals, keep track of order details, and write & save receipts.

## Class Diagram

![Class Diagram](images/taco-class-diagram.drawio.png)

## Features

- Shows the home screen with its 2 options (start order or exit program)
- Shows the order screen with options to add items, checkout, or cancel the order
- User can add any number of menu items to order, and any number of toppings to a taco
- User can choose to have taco covered
- An empty order cannot check out

## User Stories

- As a customer, I want to be able to create a new order so that I may purchase menu items.
- As a customer, I want to be able to build, check out, or cancel my order so that I can purchase exactly what I want.
- As a customer, I want to be able to customize my taco in a variety of ways so that I can purchase exactly the kind of taco I want to eat
- As a customer, I want to be able to add chips & salsa to my order so that I may enjoy them with my other selections (or on their own!)
- As a customer, I want to be able to add a drink to my order so that I can check out all parts of my meal at once.
- As a customer, I want to be able to check out so that I may review my choices, finalize my purchase, and eat my delicious food!

## Setup

Project does not require starter files.

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/Application.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'Application.main()'.

### Data and configuration

- There is a folder in the root directory called 'receipts'. This is where the receipt is stored after each checkout.

## Technologies Used

- Java 17
- IntelliJ IDEA

## Demo

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](images/menu.png)

![One feature in action](images/feature.png)

## A piece of code I am proud of

```java
 public void saveReceipt(Order order) {
        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String dateString = LocalDateTime.now().format(dateFormat);
        String path = "./receipts/" + dateString + ".txt";

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(path));
            writer.write(order.receiptString());
            writer.write(String.valueOf(order.getTotal()));

            writer.close();
        } catch (IOException e) {
            System.out.println("Something went wrong!");
        }
    }

```
I am proud of this code because it was a complex challenge that encouraged me to think deeply. I had to take it step by step in order to format the receipt properly, and
to have it written into the correct folder.

## Future Work

- I forgot to include the prices in the order display
- I want to make the project more visually appealing

## Resources

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- The Oracle Java Documentation: <https://docs.oracle.com/javase/tutorial/index.html>
- Instructor's GitHub examples: <https://github.com/RayMaroun/yearup-fall-section-8-2026>

## Author

- **Alana Kendrick**
- https://github.com/Alana-Kendrick
## Thanks

- Thank you to Raymond for the guidance and resources!