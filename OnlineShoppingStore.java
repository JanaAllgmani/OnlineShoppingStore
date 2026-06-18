package online.shopping.store;

import java.io.File;
import java.io.*;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class OnlineShoppingStore {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        User admin = new Admin(1234, "jana");
        User Customer = new Customer(5678, "sama");

        System.out.print("Enter user name: ");
        String name = input.next();

        System.out.print("Enter user Id: ");
        String Id = input.next();

        Clothes clothes = new Clothes();
        MackUp makeup = new MackUp();
        
        Admin admi=new Admin();
        Customer coustmer=new Customer();
        
        if (name.equals(admin.getUsername()) && Id.equals(admin.getUserID())) {
            System.out.println("^^^^^^^ Walcome to the Admin view ^^^^^^^");
            clothes.showItem();
            makeup.showItems();
            admi.Adminview();

        } else if (name.equals(Customer.getUsername()) && Id.equals(admin.getUserID())) {
            System.out.println("^^^^^^^ Walcome to the Customer view ^^^^^^^");
            clothes.showItem();
            makeup.showItems();
            coustmer.Customerview();
        }
        
    }//end main

}

class User {

    private int userID;
    private String usrename;
    private String password;
    private String email;
    private String usreTaype;

    public User() {
    }

    public User(int userID, String usrename, String password, String email, String usreTaype) {

        this.userID = userID;
        this.usrename = usrename;
        this.password = password;
        this.email = email;
        this.usreTaype = usreTaype;
    }

    public int getUserID() {
        return userID;
    }

    public String getUsername() {
        return usrename;
    }

    public String getpassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getUserType() {
        return usreTaype;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public void setUserName(String userName) {
        this.usrename = userName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUserType(String userType) {
        this.usreTaype = userType;
    }
}

class Admin extends User {

    
    private int userID;
    private String usrename;
    Scanner input = new Scanner(System.in);

    Clothes clothes = new Clothes();
    MackUp makeup = new MackUp();

    public Admin() {

    }//

    public Admin(int userID, String userName) {
        this.userID = userID;
        this.usrename = userName;
    }//

    public Admin(int userID, String userName, String password, String email, String userType) {
        super(userID, userName, password, email, userType);
        
    }//

    

    public void Adminview() {

        boolean exit = false;

        while (!exit) {
            System.out.println("Please choose from the following tasks : \n" + "1- Add a clothe item\n"
                    + "2- Delete a clothe item\n" + "3- Add a makeup item\n" + "4- Delete a makeup item\n"
                    + "5- Exit the menu \n" + "6- Exit the application\n");
            System.out.print("Enter your choice : ");
            int num = input.nextInt();

            try {
                switch (num) {
                    case 1:
                        System.out.println("Enter itemID, itemName, color, department, size, price.");
                        int itemID = input.nextInt();
                        String itemName = input.next();
                        String color = input.next();
                        String department = input.next();
                        String size = input.next();
                        double price = input.nextDouble();

                        clothes.setItemID(itemID);
                        clothes.setItemName(itemName);
                        clothes.setColor(color);
                        clothes.setDepartment(department);
                        clothes.setSize(size);
                        clothes.setPrice(price);

                        clothes.writeItems();
                        break;

                    case 2:
                        System.out.println("Enter an item ID to be deleted: ");
                        itemID = input.nextInt();
                        clothes.deleteItems(itemID);

                        break;
                    case 3:
                        System.out.println("Enter itemID, itemName, color, department, size, price.");
                        int itemI = input.nextInt();
                        String itemNam = input.next();
                        String brand = input.next();
                        String category = input.next();
                        String season = input.next();
                        double pric = input.nextDouble();

                        makeup.setItemID(itemI);
                        makeup.setItemName(itemNam);
                        makeup.setBrand(brand);
                        makeup.setCategory(category);
                        makeup.setSeason(season);
                        makeup.setPrice(pric);

                        makeup.writeItems();
                        break;
                    case 4:
                        System.out.println("Enter an item ID to be deleted: ");
                        itemI = input.nextInt();
                        makeup.deleteItems(itemI);
                        break;
                    case 5:
                        exit = true;
                        System.out.println("you exited the menu");
                        break;

                    case 6:
                        System.out.println("application closed");
                        System.exit(0);
                }

            } catch (Exception e) {
                System.out.println(e);

            }
        }

    }

}

class Customer extends User {

    private int userID;
    private String usrename;
    Scanner input = new Scanner(System.in);

    public Customer() {

    }

    public Customer(int userID, String userName) {
        this.userID = userID;
        this.usrename = userName;
    }

    public Customer(int userID, String userName, String password, String email, String userType){
        super(userID, userName, password, email, userType);
       
    }

   

    public void Customerview() {
        boolean exit = false;
        while (exit) {

            System.out.println("Please select an option from the following menu : \n" + "1- Bay clothe \n"
                    + "2- Bay makeup \n" + "3- Exit the menu \n" + "4- Exit the application\n");
            System.out.print("Enter your choice : ");
            int num = input.nextInt();

            switch (num) {
                case 1:
                    System.out.println("Enter an item ID to be added: ");
                    int itemID = input.nextInt();
                    System.out.print("Enter an item Quantity:");
                    int quantity = input.nextInt();

                    if (clothes.searchItems(itemID)) {
                        clothes.setItemID(itemID);
                        clothes.orderSummary(quantity);
                    } else {
                        System.out.println("The item does not exist");
                    }
                    break;
                case 2:
                    System.out.println("Enter an item ID to be deleted: ");
                    int itemID3 = input.nextInt();
                    System.out.print("Enter an item Quantity:");
                    int quantity3 = input.nextInt();
                    if (makeup.searchItems(itemID3)) {
                        makeup.setitemID(itemID3);
                        makeup.orderSummary(quantity3);
                    } else {
                        System.out.println("The item does not exist");
                    }
                    break;
                case 3:
                    exit = false;
                    System.out.println("you exited the menu");
                    break;
                case 4:
                    System.out.println("application end");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice");

            }
        }
    }
}

abstract class item {

    protected int itemID;
    String itemName;
    double price;

    item() {

    }

    item(int itemID, String itemName, double price) {
        this.itemID = itemID;
        this.itemName = itemName;
        this.price = price;
    }

    public abstract void orderSummary(int quantity);

    public abstract void showItem();

    public abstract boolean searchItem(int itemID);

    

    public abstract void writeItem();

    public abstract void deleteItem(int itemID);

    public int getitemID() {
        return itemID;
    }

    public String getitemName() {
        return itemName;
    }

    public double getprice() {
        return price;
    }

    public void setitemID(int itemID) {
        this.itemID = itemID;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    private void setDepartment(String department) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}

class Clothes extends item {

    private String color;
    private String department;
    private String size;

    public Clothes() {

    }

    public Clothes(int itemID, String itemName, String color, String department, String size, double price) {
        super(itemID, itemName, price);
        this.color = color;
        this.department = department;
        this.size = size;

    }

    public String getColor() {
        return color;
    }

    public String getDepartment() {
        return department;
    }

    public String getSize() {
        return size;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setItemID(int size) {
        this.itemID = itemID;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    @Override
    public void orderSummary(int quantity) {
        File clothesFile = new File("Clothes.txt");

        try (Scanner input = new Scanner(clothesFile)) {
            double itemPrice = 0;
            while (input.hasNext()) {
                String line = input.nextLine();
                String[] array = line.split(",");
                if (array[0].equals(itemID)) {
                    itemPrice = Double.parseDouble(array[5]);
                }

                input.close();
                System.out.println("Purchased Items: " + itemID + ", QTY= " + quantity + ", Total Price= " + (itemPrice * quantity));
                System.out.println("*******************Thank you for Shopping*******************");
            }
        } catch (FileNotFoundException ex) {
            System.out.println("File not Found: clothes.txt");
        }
    }

    @Override
    public void showItem() {
        try (Scanner scanner = new Scanner(new File("clothes.txt"))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: clothes.txt");
        }
    }

    @Override
    public boolean searchItems(int itemID) {
        File f = new File("clothes.txt");
        try (Scanner input = new Scanner(f)) {
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] parts = line.split(" ,");
                if (parts[0].equals(itemID)) {
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not Found: clothes.txt");
        }
        return false;
    }

    @Override
    public void writeItems() throws FileNotFoundException {
        if (searchItems(itemID)) {
            System.out.println("item already exists");
        } else {
            File clothesFile = new File("clothes.txt");
            ArrayList<String> clothesList = new ArrayList<>();

            try (Scanner input = new Scanner(clothesFile)) {
                while (input.hasNext()) {
                    String line = input.nextLine();
                    clothesList.add(line);
                }
                input.close();
                PrintWriter output = new PrintWriter(clothesFile);
                String newItem = itemID + "," + itemName + "," + color + "," + department + "," + size + "," + price;
                clothesList.add(newItem);
                for (int i = 0; i < clothesList.size(); i++) {
                    output.println(clothesList.get(i));
                }
                output.close();
                System.out.println("Item was added successfully!");

            } catch (FileNotFoundException ex) {
                System.out.println("File not Found: clothes.txt");
            }

        }
    }

    @Override
    void deleteItems(int itemID) {
        if (searchItems(itemID)) {

            File clothesFile = new File("clothes.txt");
            ArrayList<String> clothesList = new ArrayList<>();
            Scanner input = null;
            try {
                input = new Scanner(clothesFile);
            } catch (FileNotFoundException ex) {
                System.out.println("File not Found: clothes.txt");
            }
            String firstLine = input.nextLine();
            while (input.hasNext()) {
                String line = input.nextLine();
                clothesList.add(line);
            }
            input.close();
            ArrayList<String> updatedClothesList = new ArrayList<>();
            for (String line : clothesList) {
                String idString = line.split(",")[0];
                Integer id = Integer.valueOf(idString);
                if (!id.equals(itemID)) {
                    updatedClothesList.add(line);
                }
            }
            PrintWriter output = null;
            try {
                output = new PrintWriter(clothesFile);
            } catch (FileNotFoundException ex) {
                System.out.println("File not Found: clothes.txt");
            }
            output.println(firstLine);
            for (int i = 0; i < updatedClothesList.size(); i++) {
                output.println(updatedClothesList.get(i));
            }
            output.close();
            System.out.println("Item was deleted successfully!");
        } else {
            System.out.println("The item does not exist");
        }
    }
}



}


}

class MackUp extends item {

    private String brand;
    private String category;
    private String season;

    public MackUp() {

    }

    public MackUp(int itemID, String itemName, String brand, String category, String season, double price) {
        super(itemID, itemName, price);
        this.brand = brand;
        this.category = category;
    }

    public String getBrand() {
        return brand;
    }

    public String getCategory() {
        return category;
    }

    public String getSeason() {
        return season;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    public void setItemID(int itemI) {
        this.itemID = itemID;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    @Override
    public void orderSummary(int quantity) {
        File clothesFile = new File("MackUp.txt");

        try (Scanner input = new Scanner(clothesFile)) {
            double itemPrice = 0;
            while (input.hasNext()) {
                String line = input.nextLine();
                String[] array = line.split(",");
                if (array[0].equals(itemID)) {
                    itemPrice = Double.parseDouble(array[5]);
                }

                input.close();
                System.out.println("Purchased Items: " + itemID + ", QTY= " + quantity + ", Total Price= " + (itemPrice * quantity));
                System.out.println("*******************Thank you for Shopping*******************");
            }
        } catch (FileNotFoundException ex) {
            System.out.println("File not Found: MackUp.txt");
        }
    }

    @Override
    public void showItems() {
        try (Scanner scanner = new Scanner(new File("MackUp.txt"))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: MackUp.txt");
        }
    }

    @Override
    public boolean searchItems(int itemID) {
        File f = new File("MackUp.txt");
        try (Scanner input = new Scanner(f)) {
            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] parts = line.split(" ,");
                if (parts[0].equals(itemID)) {
                    return true;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not Found: MackUp.txt");
        }
        return false;
    }

    @Override
    public void writeItems() throws FileNotFoundException {
        if (searchItems(itemID)) {
            System.out.println("item already exists");
        } else {
            File MackUpFile = new File("MackUp.txt");
            ArrayList<String> MackUpList = new ArrayList<>();

            try (Scanner input = new Scanner(MackUpFile)) {
                while (input.hasNext()) {
                    String line = input.nextLine();
                    MackUpList.add(line);
                }
                input.close();
                PrintWriter output = new PrintWriter(MackUpFile);
                String newItem = itemID + "," + itemName + "," + brand + "," + category + "," + season + "," + price;
                MackUpList.add(newItem);
                for (int i = 0; i < MackUpList.size(); i++) {
                    output.println(MackUpList.get(i));
                }
                output.close();
                System.out.println("Item was added successfully!");

            } catch (FileNotFoundException ex) {
                System.out.println("File not Found: MackUp.txt");
            }

        }
    }

    @Override
    void deleteItems(int itemID) {
        if (searchItems(itemID)) {

            File MackUpFile = new File("MackUp.txt");
            ArrayList<String> MackUpList = new ArrayList<>();
            Scanner input = null;
            try {
                input = new Scanner(MackUpFile);
            } catch (FileNotFoundException ex) {
                System.out.println("File not Found: MackUp.txt");
            }
            String firstLine = input.nextLine();
            while (input.hasNext()) {
                String line = input.nextLine();
                MackUpList.add(line);
            }
            input.close();
            ArrayList<String> updatedMackUpList = new ArrayList<>();
            for (String line : MackUpList) {
                String idString = line.split(",")[0];
                Integer id = Integer.valueOf(idString);
                if (!id.equals(itemID)) {
                    updatedMackUpList.add(line);
                }
            }
            PrintWriter output = null;
            try {
                output = new PrintWriter(MackUpFile);
            } catch (FileNotFoundException ex) {
                System.out.println("File not Found: MackUp.txt");
            }
            output.println(firstLine);
            for (int i = 0; i < updatedMackUpList.size(); i++) {
                output.println(updatedMackUpList.get(i));
            }
            output.close();
            System.out.println("Item was deleted successfully!");
        } else {
            System.out.println("The item does not exist");
        }
    }

}
    
    



