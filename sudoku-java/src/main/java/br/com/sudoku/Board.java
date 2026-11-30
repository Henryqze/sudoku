package br.com.sudoku;
import java.util.*;
public class Board {
    private final int[][] initial = new int[9][9];
    private final int[][] values = new int[9][9];
    public Board() { newGame(); }
    public void newGame() {
        Random random = new Random();
        List<Integer> digits = new ArrayList<>();
        for(int i=1;i<=9;i++) digits.add(i);
        Collections.shuffle(digits, random);
        List<Integer> positions = new ArrayList<>();
        for(int r=0;r<9;r++) for(int c=0;c<9;c++) {
            initial[r][c] = digits.get((r*3+r/3+c)%9);
            positions.add(r*9+c);
        }
        Collections.shuffle(positions, random);
        int removed=0;
        for(int p:positions) {
            int r=p/9,c=p%9,old=initial[r][c];
            initial[r][c]=0;
            if(countSolutions(initial,2)==1) removed++; else initial[r][c]=old;
            if(removed==42) break;
        }
        reset();
    }
    private static boolean allowed(int[][] a,int r,int c,int n) {
        for(int i=0;i<9;i++) if(a[r][i]==n || a[i][c]==n) return false;
        for(int i=r/3*3;i<r/3*3+3;i++) for(int j=c/3*3;j<c/3*3+3;j++) if(a[i][j]==n) return false;
        return true;
    }
    private static int countSolutions(int[][] a,int limit) {
        for(int r=0;r<9;r++) for(int c=0;c<9;c++) if(a[r][c]==0) {
            int total=0;
            for(int n=1;n<=9;n++) if(allowed(a,r,c,n)) {
                a[r][c]=n; total+=countSolutions(a,limit-total); a[r][c]=0;
                if(total>=limit) return total;
            }
            return total;
        }
        return 1;
    }
    public boolean fixed(int r,int c){ return initial[r][c]!=0; }
    public int get(int r,int c){ return values[r][c]; }
    public boolean play(int r,int c,int n){
        if(fixed(r,c)||n<0||n>9) return false;
        int old=values[r][c]; values[r][c]=0;
        if(n!=0&&!allowed(values,r,c,n)){values[r][c]=old;return false;}
        values[r][c]=n;return true;
    }
    public void reset(){for(int r=0;r<9;r++) System.arraycopy(initial[r],0,values[r],0,9);}
    public boolean won(){for(int[] row:values) for(int n:row) if(n==0) return false; return true;}
}
