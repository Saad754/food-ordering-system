

void main() {
    MenuItem item1 = new MenuItem("Burger", 7.0);
    MenuItem item2 = new MenuItem("Pizza", 10.0);
    MenuItem item3 = new MenuItem("Chicken", 6.0);
    MenuItem item4 = new MenuItem("Rice", 5.0);
    Menu restaurantMenu = new Menu();
    restaurantMenu.addItem(item1);
    restaurantMenu.addItem(item2);
    restaurantMenu.addItem(item3);
    restaurantMenu.addItem(item4);
    Customer customer1 = new Customer("Saad",1);
    Scanner scan = new Scanner(System.in);
    Order orderOfCustomer = null;
    PaymentMethod chosenPayment = null;
    NotificationChannel chosenChannel = null;
    while (true){
        System.out.println("Enter Action to take : \n" +
                "1- View menu\n" +
                "2- Order\n" +
                "3- Print order summary\n" +
                "4- Checkout\n" +
                "5- Exit");

        int choice = scan.nextInt();
        if (choice == 1){
            customer1.viewMenu(restaurantMenu);
        }else if (choice == 2 ){
            if (orderOfCustomer == null){
                orderOfCustomer = customer1.placeOrder();
            }
                customer1.viewMenu(restaurantMenu);
                System.out.println("Please select the item you want to add to order : ");
                int orderChoice= scan.nextInt();
                orderOfCustomer.addItem(restaurantMenu.getItem(orderChoice-1));
        }else if(choice==3){
            if (orderOfCustomer == null){
                System.out.println("Please place an order first.");
            } else {
                orderOfCustomer.printSummary();
            }
        }else if (choice ==4 ){
            if (orderOfCustomer == null){
                System.out.println("Please place an order first.");
                continue;
            }
            System.out.println("Please enter payment method (1 - Cash , 2 - Card , 3- Valu)");
            int paymentChoice = scan.nextInt();
            if (paymentChoice ==1){
                chosenPayment = new CashPayment();
            }else if (paymentChoice == 2){
            chosenPayment = new CardPayment();
            }else if (paymentChoice == 3){
            System.out.println("Enter number of installments: ");
            int installments = scan.nextInt();
            chosenPayment = new InstallmentByValuPayment(installments);
        }
            System.out.println("Please enter Notification method (1 - Email , 2 - SMS)");
            int notificationChoice = scan.nextInt();
            if (notificationChoice ==1){
                chosenChannel = new EmailNotification();
            } else if (notificationChoice == 2){
                chosenChannel = new SMSNotification();
            }
            orderOfCustomer.checkout(chosenChannel,chosenPayment);
            orderOfCustomer = null;
        }else if (choice==5){
            break;
        }
        else{
            System.out.println("Choice not valid please enter 1 or 2");
        }
    }
}
