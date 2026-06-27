package com.llz.demo15IO;

import java.io.*;

public class test167 {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //高级流：序列化流，是字节流，  对象操作输出流
        //ObjectInputStream (反序列化流)  ObjectOutputStream (序列化流)
        //序列化流：可以把java中的对象写到本地文件

        //细节：使用对象输出流将对象保存到文件会出现NotSerializableException异常，需要让Javabean类实现Serializable接口
        //Serializable接口:里面没有抽象方法，是一个标记接口
        //一旦实现了这个接口，就表示当前的Student类可以被序列化

        //Java底层会根据这个类所有的量计算出一个序列号，也会随着数据进入文件,当修改Javabean时再次反序列化流时会报错，因此要固定序列号
        //同时当不想部分成员变量被序列化的时候，就可以在变量前加transient

        //序列化流
        //1.先创建学生对象
        Student s1=new Student("zhangsan",23,"南京");

        //2.创建序列化流的对象
        ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("a.txt"));
        //3.写出数据
        oos.writeObject(s1);
        //4.释放资源
        oos.close();


        //反序列化流
        ObjectInputStream ois=new ObjectInputStream(new FileInputStream("a.txt"));
        Student o = (Student)ois.readObject();
        System.out.println(o);
        ois.close();


    }
}
