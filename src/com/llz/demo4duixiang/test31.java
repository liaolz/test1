package com.llz.demo4duixiang;

public class test31 {
    public static void main(String[] args) {
        /*
        定义一个长度为三的数组，存储1到3的学生对象，对象包括学号姓名以及年龄
        要求1：再次添加一个学生对象，并且进行唯一性判断
        要求2：添加后进行打印
        要求3：通过id删除学生信息
        如果存在测删除，不存在就提示删除失败
        要求四：删除完毕后遍历所有学生信息
        要求5：查询id，如果存在就将他的年龄加1
        */
        //创建数组
        Student[] arr = new Student[3];
        //创建学生对象并添加
        Student stu1 = new Student(21, "张三", 18);
        Student stu2 = new Student(22, "李四", 19);
        Student stu3 = new Student(23, "王五", 20);
        //添加
        arr[0] = stu1;
        arr[1] = stu2;
        arr[2] = stu3;
        //要求1：再次添加一个学生对象，并进行判断：是否存满、是否已存在
        Student stu4 = new Student(24, "赵六", 20);
        boolean flag = contains(arr, stu4);
        if (flag) {
            //已存在不用添加了
            System.out.println("该id已存在，添加失败，请修改id");
        } else {
            //不存在
            //数组是否存满，没存满就直接添加
            //存满就需要创建一个新的数组
            int count = getCount(arr);
            if (count == arr.length) {
                //已存满
                //创建新的数组，把老的拷贝到新的数组中
                Student newArr[] = creatNewArr(arr);
                newArr[count] = stu4;
                //要求2
                print(newArr);
            } else {
                //getCount获取的还是下一次要添加的位置的索引
                arr[count] = stu4;
                //要求2
                print(arr);
            }
        }
        System.out.println();

        //要求2；添加后遍历所有学生信息

        //要求3：
        //先找到id在数组中的索引
        int index = getIndex(arr, 22);
        //如果存在就删除
        if (index >= 0) {
            arr[index] = null;
            print(arr);
        } else {
            //不存在就提示删除失败
            System.out.println("当前id不存在，删除失败");
        }
        System.out.println();


        //要求5
        int index2 = getIndex(arr, 21);
        if (index2 >= 0) {
            int newAge = arr[index2].getAge();
            newAge = newAge + 1;
            arr[index2].setAge(newAge);
            print(arr);
        } else {
            System.out.println("当前id不存在，修改失败");
        }
    }

    //方法判断是否存在
    public static boolean contains(Student[] arr, Student stu) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (arr[i].getId() == stu.getId()) {
                    return true;
                }
            }
        }
        return false;
    }

    //判断数组中已经存了几个元素
    public static int getCount(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                count++;
            }
        }
        return count;
    }

    //创建新的数组，把老的拷贝到新的数组中
    public static Student[] creatNewArr(Student[] arr) {
        Student[] newArr = new Student[arr.length + 1];
        //循环遍历得到老数组的每一个元素
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }
        return newArr;
    }

    //打印信息
    public static void print(Student[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                System.out.println(arr[i].getId() + "," + arr[i].getName() + "," + arr[i].getAge());
            }
        }
    }

    //找到id在数组中的索引
    public static int getIndex(Student[] arr, int id) {
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (arr[i].getId() == id) {
                    index = i;
                    return index;
                }
            }
        }
        //当循环结束后还没找到就返回-1
        return -1;
    }
}
