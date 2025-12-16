public class Even {
    public int oddEven(int value){

        for(int a = 1; a<=value ;a++){
                if(a %2 == 0){
                    return a;
                }
                 return a;
        }
       

    }
    public static void main(String[] args) {
        Even e =  new Even();
        System.out.println(e.oddEven(1));
    }
    
}
