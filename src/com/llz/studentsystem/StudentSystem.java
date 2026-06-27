package com.llz.studentsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {
    private static final String ADD_STUDENT = "1";
    private static final String DELETE_STUDENT = "2";
    private static final String UPDATE_STUDENT = "3";
    private static final String QUERY_STUDENT = "4";
    private static final String EXIT = "5";


    public static void startStudentSystem() {
        //创建集合，存储学生信息
        ArrayList<Student> StudentList = new ArrayList<>();
        loop:
        while (true) {
            System.out.println("-----------------欢迎来到学生管理系统-----------------");
            System.out.println("1：添加学生");
            System.out.println("2：删除学生");
            System.out.println("3：修改学生");
            System.out.println("4：查询学生");
            System.out.println("5：退出");
            System.out.println("请输入你的选择：");
            Scanner sc = new Scanner(System.in);
            String choose = sc.next();

            switch (choose) {
                case ADD_STUDENT -> StudentList.add(addStudent(StudentList));
                case DELETE_STUDENT -> {
                    System.out.println("请输入要删除的学生的id");
                    String id = sc.next();
                    deleteStudent(id, StudentList);
                }
                case UPDATE_STUDENT -> {
                    System.out.println("请输入要修改的学生的id");
                    String id = sc.next();
                    updateStudent(id, StudentList);
                }
                case QUERY_STUDENT -> queryStudent(StudentList);
                case EXIT -> {
                    System.out.println("退出");
                    break loop;
                    // System.exit(0);  停止虚拟机运行
                }
                default -> System.out.println("没有这个选项");
            }
        }
    }


    //添加学生
    public static Student addStudent(ArrayList<Student> StudentList) {
        //创建学生对象
        Student student = new Student();
        Scanner sc = new Scanner(System.in);
        //添加
        System.out.println("请输入学生id");
        String id = sc.next();
        student.setId(id);
        //判断id是否已经存在
        //如果想要在一次添加中保证添加
        //则可以用一个循环while
        for (int i = 0; i < StudentList.size(); i++) {
            if (StudentList.get(i).getId().equals(id)) {
                System.out.println("该id已存在，添加失败");
                return new Student();
            }
        }
        System.out.println("请输入学生姓名");
        String name = sc.next();
        student.setName(name);
        System.out.println("请输入学生年龄");
        int age = sc.nextInt();
        student.setAge(age);
        System.out.println("请输入学生地址");
        String address = sc.next();
        student.setAddress(address);
        //提示用户
        System.out.println("添加成功");

        return student;
    }

    //删除学生
    public static void deleteStudent(String id, ArrayList<Student> StudentList) {
        boolean flag = false;
        //循环遍历，判断是否存在
        for (int i = 0; i < StudentList.size(); i++) {
            if (StudentList.get(i).getId().equals(id)) {
                Student remove = StudentList.remove(i);
                StudentList.remove(remove);
                System.out.println("删除成功");
                flag = true;
                break;
            }
        }
        if (!flag) {
            System.out.println("该id不存在，删除失败");
        }
    }

    //修改学生
    public static void updateStudent(String id, ArrayList<Student> StudentList) {
        boolean flag = false;
        //循环遍历，判断是否存在
        for (int i = 0; i < StudentList.size(); i++) {
            if (StudentList.get(i).getId().equals(id)) {
                //调用添加学生，进行修改
                StudentList.set(i, addStudent(StudentList));
                flag = true;
                break;
            }
        }
        if (!flag) {
            System.out.println("该id不存在，修改失败");
        }
    }

    //查询学生
    public static void queryStudent(ArrayList<Student> StudentList) {
        int size = StudentList.size();
        if (size == 0) {
            System.out.println("当前无学生信息，请添加后再查询");
        } else {
            System.out.println("id\t姓名\t年龄\t家庭住址");
            for (int i = 0; i < size; i++) {
                Student student = StudentList.get(i);
                System.out.println(student.getId() + "\t" + student.getName() + "\t" + student.getAge() + "\t" + student.getAddress());
            }
        }
    }
}
