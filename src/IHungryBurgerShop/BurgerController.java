package IHungryBurgerShop;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class BurgerController {
    public static String generateOrderId() throws IOException{
        BufferedReader br=new BufferedReader(new FileReader("Burger.txt"));
        String line=br.readLine();
        String lastLine=null;
        while(line!=null){
            if (!line.trim().isEmpty()) { 
                lastLine = line;
            }
            line=br.readLine();
        }
        br.close();
        if(lastLine==null){
            return "B0001";
        }
        return String.format("B%04d",Integer.parseInt(lastLine.substring(1, 5))+1);
    }
    
    public static boolean addOrder(Burger burger) throws IOException{
        FileWriter fw=new FileWriter("Burger.txt",true);
        fw.write(burger.toString()+"\n");
        fw.close();
        return true;
    }
    
    public static Burger searchBurger (String orderId) throws IOException{
        BufferedReader br=new BufferedReader(new FileReader("Burger.txt"));
        String line=br.readLine();
        while(line!=null){
            if(line.substring(0, 5).equalsIgnoreCase(orderId)){
                break;
            }
            line=br.readLine();
        }
        br.close();
        if(line==null){
            return null;
        }
        String[] rowData=line.split(",");
        Burger burger=new Burger(rowData[0].trim(),
        rowData[1].trim(),
        rowData[2].trim(),
        Integer.parseInt(rowData[3].trim()),
        Integer.parseInt(rowData[4].trim())
        );
        return burger;
    }
     
    public static boolean updateBurger (Burger burger) throws IOException{
        Scanner input=new Scanner(new File("Burger.txt"));
        BurgerList burgerList=new BurgerList();
        while(input.hasNext()){
            String line=input.nextLine();
            String[] rowData=line.split(",");
            burgerList.add(new Burger(rowData[0].trim(),
        rowData[1].trim(),
        rowData[2].trim(),
        Integer.parseInt(rowData[3].trim()),
        Integer.parseInt(rowData[4].trim())
        ));
        }
        input.close();
        boolean isUpdated=burgerList.set(burger);
        new File("Burger.txt").delete();
        
        FileWriter fw=new FileWriter("Burger.txt");
        for(int i=0;i<burgerList.size();i++){
            fw.write(burgerList.get(i).toString()+"\n");
        }
        fw.close();
        return true;
    }
    
    public static  BurgerList getBurgers(String sts) throws FileNotFoundException{
        Scanner input=new Scanner(new File("Burger.txt"));
        BurgerList burgerList=new BurgerList();
        while(input.hasNext()){
            String line=input.nextLine();
            String[] rowData=line.split(",");
            if(rowData[4].equals(sts)) {
                burgerList.add(new Burger(rowData[0].trim(),
        rowData[1].trim(),
        rowData[2].trim(),
        Integer.parseInt(rowData[3].trim()),
        Integer.parseInt(rowData[4].trim())
        ));
            }
        }
        input.close();
        return burgerList;
    }
            
    public static Burger searchCustomer (String customerId) throws IOException{
        BufferedReader br=new BufferedReader(new FileReader("Burger.txt"));
        String line=br.readLine();
        while(line!=null){
            if(line.substring(6, 16).equalsIgnoreCase(customerId)){
                break;
            }
            line=br.readLine();
        }
        br.close();
        if(line==null){
            return null;
        }
        String[] rowData=line.split(",");
        Burger burger=new Burger(rowData[0].trim(),
        rowData[1].trim(),
        rowData[2].trim(),
        Integer.parseInt(rowData[3].trim()),
        Integer.parseInt(rowData[4].trim())
        );
        return burger;
    }
    
    public static  BurgerList getCustomer(String customerId) throws FileNotFoundException{
        Scanner input=new Scanner(new File("Burger.txt"));
        BurgerList burgerList=new BurgerList();
        while(input.hasNext()){
            String line=input.nextLine();
            String[] rowData=line.split(",");
            if(rowData[1].equals(customerId)) {
                burgerList.add(new Burger(rowData[0].trim(),
        rowData[1].trim(),
        rowData[2].trim(),
        Integer.parseInt(rowData[3].trim()),
        Integer.parseInt(rowData[4].trim())
        ));
            }
        }
        input.close();
        return burgerList;
    }
    
    public static  BurgerList getBurgerList() throws FileNotFoundException{
        Scanner input=new Scanner(new File("Burger.txt"));
        BurgerList burgerList=new BurgerList();
        while(input.hasNext()){
            String line=input.nextLine();
            String[] rowData=line.split(",");
            burgerList.add(new Burger(rowData[0].trim(),
        rowData[1].trim(),
        rowData[2].trim(),
        Integer.parseInt(rowData[3].trim()),
        Integer.parseInt(rowData[4].trim())
        ));
        }
        input.close();
        return burgerList;
    }
    
    public static boolean searchCust(String[] custArr, String custId) {
        for (String id : custArr) {
            if (id.equalsIgnoreCase(custId)) {
                return true;
            }
        }
    return false;
}

}
