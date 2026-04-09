import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Manager {
    public static void WriteDataToFile(String target, List<Products> productsList) {
        try {
            FileOutputStream fos = new FileOutputStream(target);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(productsList);
            fos.close();
            oos.close();

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public static List<Products> ReadDataFromFile(String target) {
         List<Products> productsList = new ArrayList<>();
         try {
             FileInputStream fis = new FileInputStream(target);
             ObjectInputStream ois = new ObjectInputStream(fis);
             productsList=(List<Products>) ois.readObject();
             fis.close();
             ois.close();
         }catch (Exception e){
             e.printStackTrace();
         }
         return productsList;
    }

    public static void main(String[] args) {
        List<Products> productsList = new ArrayList<>();
        productsList.add(new Products("P001","Laptop ThinkPad X1",1500.50,"Lenovo","Laptop doanh nhân cao cấp"));
        productsList.add(new Products("P002", "iPhone 15 Pro", 999.99, "Apple", "Điện thoại thông minh 256GB"));
        productsList.add(new Products("P003", "Chuột MX Master 3S", 99.00, "Logitech", "Chuột công thái học"));
        productsList.add(new Products("P004", "Màn hình UltraSharp", 450.75, "Dell", "Màn hình đồ họa 27 inch 4K"));
        productsList.add(new Products("P005", "Bàn phím cơ K8 Pro", 85.00, "Keychron", "Bàn phím cơ không dây Bluetooth"));
        String target = "D:\\codegym\\Module_2\\Java- Binary File\\Product Management\\List.txt";
        WriteDataToFile(target, productsList);

        List<Products> productsFormFile = ReadDataFromFile(target);
        for (Products products : productsFormFile) {
            System.out.println(products);
        }''
    }
}
