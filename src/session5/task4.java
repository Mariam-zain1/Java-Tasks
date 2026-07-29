package session5;

public class task4 {
    public static void main(String[] args){
        int [] numbers ={10,20,30};
        try{
            System.out.println(numbers[3]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("index out of bounds");
        }
    }
}
