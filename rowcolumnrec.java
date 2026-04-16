
import java.io.*;
import java.net.*;
class Main {
    static String e(String s, int col){
        int n=s.length();
        int row=n/col;
        char grid[][]= new char[row][col];int k=0;
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                grid[j][i]=s.charAt(k++);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                sb.append(grid[i][j]);
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) throws Exception{
        ServerSocket ss= new ServerSocket(4000);
        Socket soc= ss.accept();
        DataInputStream dd= new DataInputStream(soc.getInputStream());
        int k=Integer.parseInt(dd.readUTF());
        String s=dd.readUTF();
        String dec="";
        if(k>0) dec=e(s,k);
        dec=dec.replaceAll("X","");
        System.out.println(s);System.out.println(dec);
        
    }
}