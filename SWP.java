import javax.swing.*;
class SWP
{
	public static void main(String args[])
	{
		JFrame f=new JFrame("SWP");
		JButton b=new JButton("N");
		b.setBounds(100,40,50,50);
		f.add(b);
		f.setSize(600,400);
		f.setLayout(null);
		f.setVisible(true);
	}
}