package ExpenseTracker.model;
import java.time.*;

public class Entry {
    private String name;
    private LocalDate date;
    private double price;
    public Entry (String name, double price, LocalDate date){
        setDate(date);
        setName(name);
        setPrice(price);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null||name.isBlank()){
            throw new IllegalArgumentException("Name entry cannot be null/blank");
        }

        String trimmedName = name.trim();
        boolean isAllowed = false;

           for (int i = 0; i < trimmedName.length(); i++){
               char c = trimmedName.charAt(i);
               isAllowed = Character.isLetter(c)
                       || Character.isSpaceChar(c)
                       || c == '-'
                       || c == '\'';

               if (!isAllowed) {
                   throw new IllegalArgumentException("Name entry cannot contain numbers or symbols");
               }
           }
           this.name = trimmedName;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        if (date != null)
           this.date = date;
        else{
            throw new DateTimeException("Incorrect date format");
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0 && price <= 5000){
            this.price = price;
        }
       else {
           throw new IllegalArgumentException("Price cannot be 0 or lower / Price cannot be greater than 5000 ");
        }
    }
    public String toString (){
        return ("[" + date + "] " + name +": " + price);
    }

    public String toCsv (){
        return (date + ", " + name + ", " + price);
    }

    public static Entry fromCsv (String line){
        if(line != null && !line.isEmpty()) {
            String cleanLine = line.trim();
            String[] entry = cleanLine.split(", ");
            if (entry.length == 3){
                LocalDate date = LocalDate.parse(entry[0]);
                String product = entry[1];
                double price = Double.parseDouble(entry[2]);
                return new Entry(product,price,date);
            }
        }
        throw  new IllegalArgumentException("The string must not be empty or null. " +
                "The string must contain three fields date, product, and price.");
    }
}
