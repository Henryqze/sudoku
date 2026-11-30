package br.com.sudoku;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
public class Main {
    private final Board board=new Board();
    private final JButton[][] cells=new JButton[9][9];
    private final JLabel status=new JLabel("Selecione uma casa e um número.");
    private int row=-1,col=-1;
    public static void main(String[] args){SwingUtilities.invokeLater(()->new Main().show());}
    private void show(){
        JFrame frame=new JFrame("Sudoku Java");frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel root=new JPanel(new BorderLayout(12,12));root.setBorder(new EmptyBorder(16,16,16,16));
        JPanel grid=new JPanel(new GridLayout(9,9));
        for(int r=0;r<9;r++)for(int c=0;c<9;c++){
            final int rr=r,cc=c; JButton b=new JButton();cells[r][c]=b;
            b.setFont(new Font("SansSerif",Font.BOLD,20));b.setPreferredSize(new Dimension(48,48));b.setMargin(new Insets(0,0,0,0));
            b.setBorder(new MatteBorder(r%3==0?2:1,c%3==0?2:1,r==8?2:0,c==8?2:0,Color.DARK_GRAY));
            b.addActionListener(e->{if(!board.fixed(rr,cc)){row=rr;col=cc;refresh();}});grid.add(b);
        }
        JPanel bottom=new JPanel(new GridLayout(3,1,4,4)); JPanel numbers=new JPanel(new GridLayout(1,10,3,3));
        for(int n=1;n<=9;n++){final int value=n; JButton b=new JButton(""+n);b.addActionListener(e->play(value));numbers.add(b);}
        JButton clear=new JButton("X");clear.addActionListener(e->play(0));numbers.add(clear);
        JPanel actions=new JPanel();JButton reset=new JButton("Reiniciar"),next=new JButton("Novo jogo");
        reset.addActionListener(e->{board.reset();start();});next.addActionListener(e->{board.newGame();start();});actions.add(reset);actions.add(next);
        bottom.add(numbers);bottom.add(actions);bottom.add(status);root.add(new JLabel("SUDOKU  |  Complete o tabuleiro"),BorderLayout.NORTH);root.add(grid,BorderLayout.CENTER);root.add(bottom,BorderLayout.SOUTH);
        frame.setContentPane(root);refresh();frame.pack();frame.setLocationRelativeTo(null);frame.setVisible(true);
    }
    private void start(){row=col=-1;status.setText("Selecione uma casa e um número.");refresh();}
    private void play(int n){if(row<0){status.setText("Selecione uma casa livre primeiro.");return;}
        if(!board.play(row,col,n)){status.setText("Jogada inválida: número repetido.");return;}
        refresh();status.setText(board.won()?"Parabéns! Sudoku concluído!":"Jogada registrada.");}
    private void refresh(){for(int r=0;r<9;r++)for(int c=0;c<9;c++){
        JButton b=cells[r][c];int n=board.get(r,c);b.setText(n==0?"":""+n);b.setOpaque(true);b.setContentAreaFilled(true);
        b.setBackground(r==row&&c==col?new Color(170,210,255):board.fixed(r,c)?new Color(220,225,232):Color.WHITE);
        b.setForeground(board.fixed(r,c)?Color.BLACK:new Color(20,80,160));}}
}
