/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Technician;

import java.awt.Color;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import javax.swing.*;
import java.io.IOException;
import java.util.ArrayList;
public class UpdateProfileForm extends JFrame{
    private String id;

    public UpdateProfileForm(String TechID){
        this.id = TechID;
        
        setTitle("Update Profile");
        setSize(550,500);
        setLayout(null);
        getContentPane().setBackground(Color.gray);
        
        JLabel title = new JLabel("Update Profile");
        title.setBounds(100,20,200,50);
        
        JLabel newpassword = new JLabel("New Password");
        newpassword.setBounds(50,80,120,30);
        JLabel confirmpassword = new JLabel("Confirm Password");
        confirmpassword.setBounds(50,120,120,30);
        
        JTextField txtnew = new JTextField();
        txtnew.setBounds(170,80,120,30);
        JTextField txtconfirm = new JTextField();
        txtconfirm.setBounds(170,120,120,30);
        
        JButton update = new JButton("Update");
        update.setBounds(180,250,120,30);
        
        update.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String newpwd = txtnew.getText();
                String conpwd = txtconfirm.getText();
                
                if(newpwd.isEmpty()||conpwd.isEmpty()){
                    JOptionPane.showMessageDialog(UpdateProfileForm.this,"Please fill all felds!");
                }
                else{
                    if(newpwd.equals(conpwd)){
                        boolean success = updPassword(newpwd);
                        if(success){
                            JOptionPane.showMessageDialog(UpdateProfileForm.this,"Update Successful!");
                            dispose();
                        }
                        else{
                            JOptionPane.showMessageDialog(UpdateProfileForm.this,"Update unsuccessful!Please check your id.");
                        }
                    }
                    else{
                        JOptionPane.showMessageDialog(UpdateProfileForm.this,"Please make sure your password!");
                    }
                }
            }
        });
        
        add(title);
        add(newpassword);
        add(confirmpassword);
        add(txtnew);
        add(txtconfirm);
        add(update);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
    private boolean updPassword(String password){
        String filepath = "database.txt";
        List<String> lines = new ArrayList<>();
        boolean section = false;
        boolean found = false;
        try(BufferedReader br = new BufferedReader(new FileReader(filepath))){
            String line;
            while((line = br.readLine())!=null){
                if(line.contains("[Users]")){
                    section = true;
                    lines.add(line);
                    continue;
                }
                if(section && line.contains("[")){
                    section = false;
                }
                if(section && !line.trim().isEmpty()){
                    String[] data = line.split(",");
                    if(data.length>=4){
                        if(data[0].trim().equals(this.id)){
                            data[1] = password;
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
                for(String line : lines){
                    bw.write(line);
                    bw.newLine();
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
