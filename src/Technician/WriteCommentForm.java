/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Technician;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
public class WriteCommentForm extends JFrame{
    private String id;

    public WriteCommentForm(String AppointmentID){
        this.id = AppointmentID;
        
        setTitle("Comment");
        setSize(550,500);
        setLayout(null);
        getContentPane().setBackground(Color.gray);
        
        JLabel title = new JLabel("Comment");
        title.setBounds(100,20,200,50);
 
        JTextArea txtcomment = new JTextArea();
        txtcomment.setBounds(100,80,300,100);
        
        JButton send = new JButton("Send");
        send.setBounds(180,250,120,30);
        
        send.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String comment = txtcomment.getText();
                boolean success = complete(comment);
                if(success){
                    JOptionPane.showMessageDialog(WriteCommentForm.this, "Comment sent successful!");
                    dispose();
                }
                else{
                    JOptionPane.showMessageDialog(WriteCommentForm.this, "Comment sent unsuccessfully!");
                }
            }
        });
        
        add(title);
        add(txtcomment);
        add(send);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    private boolean complete(String comment){
        String filepath = "database.txt";
        List<String> lines = new ArrayList<>();
        boolean section = false;
        boolean found = false;
        try(BufferedReader br = new BufferedReader(new FileReader(filepath))){
            String line;
            while((line = br.readLine())!=null){
                if(line.contains("[Appointments]")){
                    section = true;
                    lines.add(line);
                    continue;
                }
                if(section && line.contains("[")){
                    section = false;
                }
                if(section && !line.trim().isEmpty()){
                    String[] data = line.split(",");
                    if(data.length>=7){
                        if(data[0].trim().equals(this.id)){
                            data[6] = "Wait for checking";
                            String newLine = String.join(",",data);
                            lines.add(newLine);
                            found = true;  
                            continue;
                        }
                    }
                }
                lines.add(line);
            }
        }
        catch(IOException e){
            JOptionPane.showMessageDialog(this,"found error:"+e.getMessage());
            return false;
        }
        if(found){
            try(BufferedWriter bw = new BufferedWriter(new FileWriter(filepath))){
                boolean techComment = false;
                for(String line : lines){
                    bw.write(line);
                    bw.newLine();
                    if(line.trim().equals("[Comments]")){
                        String Comment = this.id + "," + comment;
                        bw.write(Comment);
                        bw.newLine();
                        continue;
                    }
                }
                return true;
            }
            catch(IOException e){
                JOptionPane.showMessageDialog(this,"write error:"+e.getMessage());
                return false;
            }
        }
        return false;
    }
    
}
