package com.llz.demo7duixiang2;

public class test57 {
    public static void main(String[] args) {
        //当类跟类之间，存在相同的内容，并满足子类是父类中的一种，就可以考虑用继承
        //继承只能单继承，不能多继承，但可以多层继承
        //所有类都直接或间接继承于object
        Ragdoll rd = new Ragdoll();
        rd.eat();
        rd.drink();
        Husky h=new Husky();
        h.eat();
        h.drink();
        h.breakHome();
        //子类只能访问父类中非私有的成员
        //子类继承成员方法只可以继承父类虚方法表中的
        //虚方法表：非private,非static，非final.

        //继承中成员变量的访问：就近原则
        //要想使用父类用 super关键字
        //成员方法访问：就近原则，super
        //方法的重写：@Override,会覆盖虚方法表中的方法
        //方法中的方法名称、形参列表要一致，访问权限大于等于父类，返回值小于等于父类，所以尽量与父类保持一致
        //构造方法：不能继承，先访问父类的无参构造方法，在执行自己的
        //  super(); 不写也存在，父类的无参构造，一定要写在子类的无参构造第一行
        //子类继承有参构造：super(父类的成员变量)，手动书写
        //this(_,_)访问本类其他构造，给一些数据默认值时使用；

        //多态
        //前提要有继承或实现关系 Animal d=new Dog;（有父类引用指向子类对象）
        //有方法重写
        //多态调用成员变量：编译看左边，运行也看左边（在左边的类中看有没有这个变量，获取左边类的变量值）父类调用
        //调用成员方法：编译看左边，运行看右边（看左边父类中有没有这个方法，，调用子类中的方法）也是父类调用但虚方法表覆盖
        //弊端：不能使用子类的特有方法，Dog b=(Dog) d转换时不能转化成其他类型，Cat不能  instanceof
        Animal a=new Dog();
        //新特性
        if(a instanceof Dog d){
            d.drink();
        }else if(a instanceof Cat c){
            c.catchMouse();
        }
       /* if(a instanceof Dog){
            Dog d=(Dog)a;
            d.drink();
        }else if(a instanceof Cat){
            Cat c=(Cat)a;
            c.catchMouse();
        }*/
    }
}
