import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Calculator implements ActionListener {
	
	
	boolean isoperatorcliked=false;
	
	JFrame jf;
	JLabel displaylabel;
	JButton  sevenbutton;
	JButton  eightbutton;
	JButton  ninebutton;
	JButton  fourbutton;
	JButton  fivebutton;
	JButton  sixbutton;
	JButton  onebutton;
	JButton  twobutton;
	JButton  threebutton;
	JButton  dotbutton;
	JButton  zerobutton;
	JButton  equalbutton;
	JButton  divisionbutton;
	JButton  multiplicationbutton;
	JButton  subtractionbutton,rightbracket,leftbracket,square;
	JButton  additionbutton;
	JButton clearbutton;
	
	String oldvalue;
	
	char operator;
	
	public Calculator(){
		jf=new JFrame("Calculator");
		jf.setLayout(null);
		jf.setSize(450,620);
		jf.setLocation(300, 150);
		
		displaylabel=new JLabel();
		displaylabel.setBounds(30, 20, 370, 80);
		displaylabel.setBackground(Color.gray);
		displaylabel.setOpaque(true);
		displaylabel.setHorizontalAlignment(SwingConstants.RIGHT);
		displaylabel.setForeground(Color.WHITE);		
		jf.add(displaylabel);
		
		clearbutton=new JButton("c");
		clearbutton.setBounds(30, 130, 70, 70);	
		clearbutton.setFont(new Font("Arial",Font.PLAIN,50));
	    clearbutton.addActionListener(this);
		jf.add(clearbutton);
		
		leftbracket=new JButton("(");
		leftbracket.setBounds(130,130 ,70 ,70 );
		leftbracket.setFont(new Font("Arial",Font.PLAIN,40));
		leftbracket.addActionListener(this);
		jf.add(leftbracket);
		
		rightbracket=new JButton(")");
		rightbracket.setBounds(230, 130, 70, 70);
		rightbracket.setFont(new Font("Arial",Font.PLAIN,40));
		rightbracket.addActionListener(this);
		jf.add(rightbracket);
		
		square=new JButton( "√");
		square.setBounds(330, 130, 70, 70);
		square.setFont(new Font("Arial",Font.PLAIN,40));
		square.addActionListener(this);
		jf.add(square);		
		
		sevenbutton=new JButton("7");
		sevenbutton.setBounds(30, 220, 70, 70);
		sevenbutton.setFont(new Font("Arial", Font.PLAIN, 40));
		sevenbutton.addActionListener(this);
		jf.add(sevenbutton);
		
		eightbutton=new JButton("8");
		eightbutton.setBounds(130, 220, 70, 70);
		eightbutton.setFont(new Font("Arial", Font.PLAIN, 40));
		eightbutton.addActionListener(this);
		jf.add(eightbutton);
		
		ninebutton=new JButton("9");
		ninebutton.setBounds(230, 220, 70, 70);
		ninebutton.setFont(new Font("Arial", Font.PLAIN, 40));
		ninebutton.addActionListener(this);
		jf.add(ninebutton);
		
		fourbutton=new JButton("4");
		fourbutton.setBounds(30, 310, 70, 70);
		fourbutton.setFont(new Font("Arial", Font.PLAIN, 40));
		fourbutton.addActionListener(this);
		jf.add(fourbutton);
		
		fivebutton=new JButton("5");
		fivebutton.setBounds(130, 310, 70, 70);
		fivebutton.setFont(new Font("Arial", Font.PLAIN, 40));
		fivebutton.addActionListener(this);
		jf.add(fivebutton);
		
		sixbutton=new JButton("6");
		sixbutton.setBounds(230, 310, 70, 70);
		sixbutton.setFont(new Font("Arial", Font.PLAIN, 40));
		sixbutton.addActionListener(this);
		jf.add(sixbutton);
		
	    onebutton=new JButton("1");
		onebutton.setBounds(30, 400, 70, 70);
		onebutton.setFont(new Font("Arial", Font.PLAIN, 40));
		onebutton.addActionListener(this);
		jf.add(onebutton);
		
		twobutton=new JButton("2");
		twobutton.setBounds(130, 400, 70, 70);
		twobutton.setFont(new Font("Arial", Font.PLAIN, 40));
		twobutton.addActionListener(this);
		jf.add(twobutton);
		
		threebutton=new JButton("3");
		threebutton.setBounds(230, 400, 70, 70);
		threebutton.setFont(new Font("Arial", Font.PLAIN, 40));
		threebutton.addActionListener(this);
		jf.add(threebutton);
		
		dotbutton=new JButton(".");
		dotbutton.setBounds(30, 490, 70, 70);
		dotbutton.setFont(new Font("Arial", Font.PLAIN, 40));
		dotbutton.addActionListener(this);
		jf.add(dotbutton);
		
		zerobutton=new JButton("0");
		zerobutton.setBounds(130, 490, 70, 70);
		zerobutton.setFont(new Font("Arial", Font.PLAIN, 40));
		zerobutton.addActionListener(this);
		jf.add(zerobutton);
		
		equalbutton=new JButton("=");
		equalbutton.setBounds(230, 490, 70, 70);
		equalbutton.setFont(new Font("Arial", Font.PLAIN, 40));
		equalbutton.addActionListener(this);
		jf.add(equalbutton);
		
		divisionbutton=new JButton("/");
		divisionbutton.setBounds(330, 220, 70, 70);
	    divisionbutton.setFont(new Font("Arial", Font.PLAIN, 40));
	    divisionbutton.addActionListener(this);
		jf.add(divisionbutton);
		
		multiplicationbutton=new JButton("x");
		multiplicationbutton.setBounds(330, 310, 70, 70);
		multiplicationbutton.setFont(new Font("Arial", Font.PLAIN, 40));
		multiplicationbutton.addActionListener(this);
		jf.add(multiplicationbutton);
		
		subtractionbutton=new JButton("-");
		subtractionbutton.setBounds(330, 400, 70, 70);
		subtractionbutton.setFont(new Font("Arial", Font.PLAIN, 40));
		subtractionbutton.addActionListener(this);
		jf.add(subtractionbutton);
		
		additionbutton=new JButton("+");
		additionbutton.setBounds(330, 490, 70, 70);
	    additionbutton.setFont(new Font("Arial", Font.PLAIN, 40));
	    additionbutton.addActionListener(this);
		jf.add(additionbutton);	
		
		
				
		
		jf.setVisible(true);
		jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		
	}
	
	public static void main(String[] args) {
		Calculator cs=new Calculator();
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		
		
		
		if(e.getSource() ==sevenbutton) {
			
			if(isoperatorcliked) {
				
				displaylabel.setText("7");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+"7");
			}
			
					
		}else if(e.getSource()==eightbutton) {
            if(isoperatorcliked) {
				
				displaylabel.setText("8");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+"8");
			}
		}else if(e.getSource()==ninebutton) {

			if(isoperatorcliked) {
				
				displaylabel.setText("9");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+"9");
			}
			
			
		}else if(e.getSource()==fourbutton) {

			if(isoperatorcliked) {
				
				displaylabel.setText("4");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+"4");
			}
			
		}else if(e.getSource()==fivebutton) {

			if(isoperatorcliked) {
				
				displaylabel.setText("5");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+"5");
			}
			
		}else if(e.getSource()==sixbutton) {

			if(isoperatorcliked) {
				
				displaylabel.setText("6");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+"6");
			}
			
		}else if(e.getSource()==onebutton) {

			if(isoperatorcliked) {
				
				displaylabel.setText("1");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+"1");
			}
			
		}else if(e.getSource()==twobutton) {

			if(isoperatorcliked) {
				
				displaylabel.setText("2");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+"2");
			}
			
		}else if(e.getSource()==threebutton) {

			if(isoperatorcliked) {
				
				displaylabel.setText("3");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+"3");
			}
			
		}else if(e.getSource()==dotbutton) {

			if(isoperatorcliked) {
				
				displaylabel.setText(".");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+".");
			}
		}else if(e.getSource()==zerobutton) {

			if(isoperatorcliked) {
				
				displaylabel.setText("0");
				isoperatorcliked=false;
			}else {
			
				displaylabel.setText(displaylabel.getText()+"0");
			}
		
		
		
		
		
		
		
		
		
		
		}else if(e.getSource()==equalbutton) {
			
			String newvalue=displaylabel.getText();
			float oldvaluef=Float.parseFloat(oldvalue);
			float newvaluef=Float.parseFloat(newvalue);
			
			float result;
			
			switch(operator) {
			case '+':
				result=oldvaluef+newvaluef;
				displaylabel.setText(result+"");
				break;
			case '-':
				result=oldvaluef-newvaluef;
				displaylabel.setText(result+"");
				break;
			case '*':
				result=oldvaluef*newvaluef;
				displaylabel.setText(result+"");
				break;
			case '/':
				result=oldvaluef/newvaluef;
				displaylabel.setText(result+"");
				break;
			case'^':
				result=oldvaluef*oldvaluef;
				displaylabel.setText(result+"");
				break;
			}
			
					
		
		
		}else if(e.getSource()==additionbutton) {			
			isoperatorcliked=true;
			operator='+';
			oldvalue=displaylabel.getText();
			
			
			
			
		
		}else if(e.getSource()==subtractionbutton) {			
			isoperatorcliked=true;
			operator='-';
			displaylabel.setText("+");
			oldvalue=displaylabel.getText();		
		
		}else if(e.getSource()==multiplicationbutton) {			
			isoperatorcliked=true;
			operator='*';
			oldvalue=displaylabel.getText();		
		
		}else if(e.getSource()==divisionbutton) {			
			isoperatorcliked=true;
			operator='/';
			oldvalue=displaylabel.getText();	
			
		
		}else if(e.getSource()==clearbutton) {
			displaylabel.setText("");
			
		}else if(e.getSource()==square) {
			isoperatorcliked=true;
			operator='^';
			oldvalue=displaylabel.getText();
		}else if(e.getSource()==leftbracket) {
			displaylabel.setText("(");
			
		}else if(e.getSource()==rightbracket) {
			displaylabel.setText(")");
		}
		
	}
	
	

}
