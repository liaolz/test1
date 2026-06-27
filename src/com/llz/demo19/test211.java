package com.llz.demo19;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.io.SAXReader;

import java.io.File;
import java.util.List;

public class test211 {
    public static void main(String[] args) throws DocumentException {
        //xml文件，作为配置文件（用来保存程序运行的参数）,是一种可扩展的标记语言，用来描述数据
        //配置文件：(txt)    properties，键值对的形式     xml
        //标签：<标签名>标签内容</标签名>，也称为元素，标签的名字自己定义,<username>llz</username>

        //后缀必须是xml，第一行必须是文档申明<?xml version="1.0" encoding="utf-8" ?>,分别是版本号码（必须是1.0），编码
        //标签由一对尖括号和合法标识符组成：<name></name>,必须存在一个根标签，有且只能有一个,根标签也是标签写在最外面
        //标签成对出现，特殊的标签可以不成对但是要有结束标签，如<br/>
        //标签中可以定义属性，属性要和标签用空格隔开，属性值用引号
        //特殊字符：< >  & ' " 分别要用其他符号替换 &lt;  &gt;  &amp;  &apos;  &quot;
        //<![CDATA[  <<<>>>  ]]>在这里面的不会有特殊字符，会直接意义

        //xml的文档约束，限定属性和标签书写，DTD,schema
        //引入本地dtd：<!DOCTYPE 根元素名称 SYSTEM 'DTD文件路径'>
        //xsd,schema的后缀名，本身也是xml文件，只需要在上面加上xmlns="约束地址，和schema的targetNamespace保持一致"

        //xml解析，dom4j
        //Document对象：整个文档
        //Element:标签   Attribute:属性   Text:文本内容 ---->Node对象
        //1.创建解析器对象
        SAXReader saxReader = new SAXReader();
        //2.利用解析器读取xml文件并返回文档对象
        Document document = saxReader.read(new File("src\\com\\llz\\demo19\\nnn.xml"));//拿到了xml文件的整体
        //3.一层一层解析
        Element root = document.getRootElement();
        //System.out.println(root);
        //4.获取根标签的子标签
        List<Element> list = root.elements();//里面可以传递String,获取相同的名字的标签
        for (Element element : list) {
            //System.out.println(element.getName());//只有三个，只能获取子标签
            //5.继续获取里面的内容
            //获取属性id
            String idValue = element.attribute("id").getText();
            //标签name
            String nameValue = element.element("name").getText();
            //标签age
            String ageValue = element.element("age").getText();
            //可以封装成对象，数字需要从字符串转换成int
            System.out.println(idValue+", "+nameValue+", "+ageValue);

        }


        //xpath技术：信息检索
        //依赖于dom4j，

        //1.获取document对象，解析器对象，读取本地xml文件
        //2.利用Xpath快速检索
        //一个/表示单级  //表示多级
        //方案：绝对路径：一层一层往下找，从根节点开始，不能跨级,/根/父/子
        //相对路径:先得到根节点，再往下找
        // 全文检索 ://标签名  //标签名/name (表示无论在哪里，但是name是子节点) //标签名//name(表示无论在哪，但name是子孙节点)
        // 属性查找：查属性：//@属性名  查有指定属性的标签：//元素名[@属性名]  //元素名[@属性名=‘值’]：值也相同
        //检索单个:document.selectSingleNode("");
        //检索多个:document.selectNodes("");
        List<Node> list1 = document.selectNodes("/students/student/name");
        //System.out.println(list1.size());//3
//        for (Node element : list1) {
//            System.out.println(element.getText());
//        }
//        Element element = (Element) document.selectSingleNode("/students/student/name");
//        System.out.println(element.getText());//zhangsan,获取第一个

        //利用相对路径
        Element element = (Element) document.getRootElement().selectSingleNode("./student/age");
        System.out.println(element.getText());//23

        //全文检索



    }
}
