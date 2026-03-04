
package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Rules extends JFrame implements ActionListener{

    String name;
    JButton start, back;
    
    Rules(String name) {
        this.name = name;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Welcome " + name + " to Practice Quiz");
        heading.setBounds(50, 20, 700, 30);
        heading.setFont(new Font("Viner Hand ITC", Font.BOLD, 28));
        heading.setForeground(new Color(30, 144, 254));
        add(heading);
        
        JLabel rules = new JLabel();
        rules.setBounds(20, 90, 700, 456);
        rules.setFont(new Font("Tahoma", Font.PLAIN, 16));
        rules.setText(
            "<html>"+ 
                "1. The quiz consists of questions based on the Java programming language. All questions are multiple-choice." + "<br><br>" +
                "2. Each correct answer will earn you 10 points. There are no negative marks for incorrect answers. The final score will be based on the cumulative points." + "<br><br>" +
                "3. Participants are allowed only one attempt at the quiz. Once you submit your answers, you cannot retake the quiz." + "<br><br>" +
                "4. Cheating, using external resources, or collaborating with others during the quiz is strictly prohibited. Violators will be disqualified." + "<br><br>" +
                "5. Please ensure you have a stable internet connection and use a compatible browser (e.g., Chrome, Firefox) to access the quiz application." + "<br><br>" +
                "6. Each question has a specified time limit of 15 seconds. Make sure to manage your time effectively for each question." + "<br><br>" +
                "7. At the end of the quiz, your answers will be automatically submitted. Do not exit or refresh the page before completing the quiz." + "<br><br>" +
                "8. Are you ready to embrace the challenge? Let the Java Programming 'Practice Quiz' begin!" + "<br><br>" +
            "<html>"
        );
        add(rules);
        
        back = new JButton("Back");
        back.setBounds(250, 550, 100, 30);
        back.setBackground(new Color(30, 144, 254));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        
        start = new JButton("Start");
        start.setBounds(400, 550, 100, 30);
        start.setBackground(new Color(30, 144, 254));
        start.setForeground(Color.WHITE);
        start.addActionListener(this);
        add(start);
        
        setSize(800, 650);
        setLocation(350, 100);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == start) {
            setVisible(false);
            new Quiz(name);
        } else {
            setVisible(false);
            new Login();
        }
    }
    
    public static void main(String[] args) {
        new Rules("User");
    }
}
