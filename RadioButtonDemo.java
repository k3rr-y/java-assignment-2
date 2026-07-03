import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    JLabel imageLabel;

    JRadioButton bird, cat, dog, rabbit, pig;

    public RadioButtonDemo() {

        setTitle("Radio Button Demo");
        setSize(500,350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        ButtonGroup group = new ButtonGroup();

        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        add(bird);
        add(cat);
        add(dog);
        add(rabbit);
        add(pig);

        imageLabel = new JLabel();

        add(imageLabel);

        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String pet = "";

        if(bird.isSelected()){
            pet="Bird";
            ImageIcon icon = new ImageIcon("images/Screenshots/bird.jpg");
System.out.println(icon.getImageLoadStatus());
imageLabel.setIcon(icon);
        }

        if(cat.isSelected()){
            pet="Cat";
            ImageIcon icon = new ImageIcon("images/Screenshots/cat.jpg");
System.out.println(icon.getImageLoadStatus());
imageLabel.setIcon(icon);
        }

        if(dog.isSelected()){
            pet="Dog";
            ImageIcon icon = new ImageIcon("images/Screenshots/dog.jpg");
System.out.println(icon.getImageLoadStatus());
imageLabel.setIcon(icon);
        }

        if(rabbit.isSelected()){
            pet="Rabbit";
            ImageIcon icon = new ImageIcon("images/Screenshots/rabbit.jpg");
System.out.println(icon.getImageLoadStatus());
imageLabel.setIcon(icon);

        }

        if(pig.isSelected()){
            pet="Pig";
            ImageIcon icon = new ImageIcon("images/Screenshots/pig.jpg");
System.out.println(icon.getImageLoadStatus());
imageLabel.setIcon(icon);
        }

        JOptionPane.showMessageDialog(this,"You selected "+pet);
    }

    public static void main(String[] args) {

        new RadioButtonDemo();

    }
}
    

