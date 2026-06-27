package com.llz.demo8API;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyJFrame extends JFrame implements ActionListener {
    JButton question1 = new JButton("答案一");
    JButton question2 = new JButton("答案二");
    JButton question3 = new JButton("答案三");

    //决定是否显示按钮
    boolean flag = false;
    JButton dadBut=new JButton("认输");

    public MyJFrame() {
        initJFrame();

        initView();

        this.setVisible(true);
    }

    private void initView() {
        this.getContentPane().removeAll();

        if(flag){
            dadBut.setBounds(50,20,100,30);
            dadBut.addActionListener(this);
            this.getContentPane().add(dadBut);
        }

        JLabel text = new JLabel("问题");
        text.setFont(new Font("微软雅黑", 0, 30));
        text.setBounds(120, 150, 300, 50);

        question1.setBounds(200, 250, 100, 30);
        question2.setBounds(200, 325, 100, 30);
        question3.setBounds(200, 400, 100, 30);

        question1.addActionListener(this);
        question2.addActionListener(this);
        question3.addActionListener(this);

        this.getContentPane().add(text);
        this.getContentPane().add(question1);
        this.getContentPane().add(question2);
        this.getContentPane().add(question3);

        this.getContentPane().repaint();

    }

    private void initJFrame() {
        //设置宽高
        this.setSize(500, 600);
        //设置标题
        this.setTitle("趣味问答");
        //设置关闭模式
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //设置置顶
        this.setAlwaysOnTop(true);
        //居中
        this.setLocationRelativeTo(null);
        //取消内部默认布局
        this.setLayout(null);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == question1) {
            System.out.println("点击了答案一");
            showJDialog("马上关机");
            flag = true;
            initView();
        } else if (source == question2) {
            System.out.println("点击了答案二");
            flag = true;
            initView();
        } else if (source == question3) {
            System.out.println("点击了答案三");
            flag = true;
            initView();
        }else if (source == dadBut) {
            System.out.println("点击认输");
        }
    }

    public void showJDialog(String content) {
        //创建一个弹框对象
        JDialog jDialog = new JDialog();
        //给弹框设置大小
        jDialog.setSize(200,150);
        //让弹框置顶
        jDialog.setAlwaysOnTop(true);
        //让弹框居中
        jDialog.setLocationRelativeTo(null);
        //关闭模式
        jDialog.setModal(true);

        JLabel warning = new JLabel(content);
        warning.setBounds(0,0,200,150);
        jDialog.getContentPane().add(warning);

        jDialog.setVisible(true);
    }
}
