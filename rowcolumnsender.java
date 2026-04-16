import java.io.*;
import java.util.*;
import java.net.*;
class Sender {
    static String e(String s, int col){
        int n=s.length();
        int row = (int)Math.ceil((double)n / col);
        char grid[][]= new char[row][col];int k=0;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(k<n){
                    grid[i][j]=s.charAt(k++);
                }
                else grid[i][j]='X';
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                sb.append(grid[j][i]);
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) throws Exception {
        Socket ss= new Socket("localhost",4000);
        DataOutputStream d= new DataOutputStream(ss.getOutputStream());
        String s= "HelloWorld";
        int k=3;
        String enc=e(s,k);
        System.out.println(enc);
        d.writeUTF(String.valueOf(k));
        d.writeUTF(enc);
        ss.close();
    }
}