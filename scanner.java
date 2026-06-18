    public void deleteItem(String itemID) throws FileNotFoundException {
      
        
            if (searchItems(itemID)) {
            File clothesFile = new File("clothes.txt");
            ArrayList<String> clothesList = new ArrayList<>();
            Scanner input = new Scanner(clothesFile);
            while (input.hasNext()) {
                String line = input.nextLine();
                clothesList.add(line);
            }
            input.close();

            for (int i = 0; i <= 4; i++) {
                if (clothesList.get(i).equals(itemID)) {
                    clothesList.remove(i);
                }

            }
        
        try (PrintWriter writer = new PrintWriter("clothes.txt")) {
            for (String line :clothesList ) {
                writer.println(line);
            }
            System.out.println("Item with ID " + itemID + " deleted successfully!");
        } catch (IOException e) {
            System.out.println("Error deleting item: " + e.getMessage());
        }
    }

    
        else{
                        System.out.println("The item does not exist");
    }
}
