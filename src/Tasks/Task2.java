package Tasks;

public class Task2 {
    public static void main(String[] args){
        String chessMassive[][] = new String[8][8];

        for (int i = 0; i < chessMassive.length; i++){
            for (int j = 0; j < chessMassive[i].length; j++){
                if ((i + j) % 2 == 0){
                    chessMassive[i][j] = "W ";
                }else{
                    chessMassive[i][j] = "B ";
                }
                System.out.print(chessMassive[i][j]);
            }
            System.out.println();
        }
    }
}
