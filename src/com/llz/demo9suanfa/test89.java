package com.llz.demo9suanfa;

public class test89 {
    public static void main(String[] args) {
        //分块查找:
        //前一块中的最大数据，小于后一块中的所有数据（块内无序，块间有序）
        //块数数量一般等于数字的个数开根号，比如一共有16个数字一般分成4块
        //先确定要查找的数据在哪一块，然后再块内挨个查找

        //定义一个类分别来存储每一块
        //再把这些对象放到数组中，索引表
        //先确定要查找的数字在哪一个块中，然后在块中再查找

        int[] arr = {16, 5, 9, 12, 21, 18,
                32, 23, 37, 26, 45, 34,
                50, 48, 61, 52, 73, 66};

        //先把数据分块
        //分成 18开根号 4.24块 每个块18/4=4.5个

        //创建三个块的对象
        Block b1 = new Block(16, 0, 5);
        Block b2 = new Block(45, 6, 11);
        Block b3 = new Block(73, 12, 17);
        //定义数组来管理三个块的对象
        Block[] blockArr = {b1, b2, b3,};

        //定义一个变量用来记录要查找的元素
        int num = 73;

        //调用方法，
        int index = getIndex(blockArr, arr, num);

        System.out.println(index);


        //分块查找：数据无规则，不是前一块的最大数据小于后一块的数据
        //可以把数据分为彼此无交集的块
        int[] arr2 = {27, 22, 30, 40, 36,
                13, 19, 16, 20,
                7, 10,
                43, 50, 48};
        int num2 = 48;

        //把数据分成彼此范围不相交的块
        //创建块的对象
        Block2 b4 = new Block2(40, 22, 0, 4);
        Block2 b5 = new Block2(20, 13, 5, 8);
        Block2 b6 = new Block2(10, 7, 9, 10);
        Block2 b7 = new Block2(50, 43, 11, 13);
        //定义数组存储块
        Block2[] blockArr2 = {b4, b5, b6, b7};

        int index2 = getIndex2(blockArr2, arr2, num2);
        System.out.println(index2);

    }

    //利用分块查找的原理，查询number的索引
    private static int getIndex(Block[] blockArr, int[] arr, int num) {
        //确定number在哪一个块中
        int index = findIndexBlock(blockArr, num);
        if (index == -1) {
            //表示当前number不在数组中
            return -1;
        }
        //获取这一块的起始索引和结束索引
        Block block = blockArr[index];
        int startIndex = block.getStartIndex();
        int endIndex = block.getEndIndex();

        //遍历查找
        for (int i = startIndex; i <= endIndex; i++) {
            if (arr[i] == num) {
                return i;
            }
        }
        return -1;
    }

    //定义一个方法确定要查找的数字在哪一个块中
    public static int findIndexBlock(Block[] blockArr, int number) {
        //从0索引开始遍历，如果number小于max，那么就表示number在这一个块中
        for (int i = 0; i < blockArr.length; i++) {
            Block block = blockArr[i];
            if (number <= block.getMax()) {
                return i;
            }
        }
        return -1;
    }


    //查找number的索引
    public static int getIndex2(Block2[] blockArr, int[] arr, int num) {
        //先确定数字在哪一个块中
        int index = findIndexBlock2(blockArr, num);
        if (index == -1) {
            //表示当前数字不在数组中
            return -1;
        }
        Block2 block2 = blockArr[index];
        int startIndex = block2.getStartIndex();
        int endIndex = block2.getEndIndex();
        for (int i = startIndex; i <= endIndex; i++) {
            if (arr[i] == num) {
                return i;
            }
        }
        return -1;
    }

    //先确定数字在哪一个块中
    public static int findIndexBlock2(Block2[] blockArr, int number) {
        for (int i = 0; i < blockArr.length; i++) {
            Block2 block2 = blockArr[i];
            if (number <= block2.getMax() && number >= block2.getMin()) {
                return i;
            }
        }
        return -1;
    }
}

class Block {
    private int max;//最大值
    private int startIndex;//起始索引
    private int endIndex;//结束索引

    public Block() {
    }

    public Block(int max, int startIndex, int endIndex) {
        this.max = max;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    public int getMax() {
        return max;
    }

    public void setMax(int max) {
        this.max = max;
    }

    public int getStartIndex() {
        return startIndex;
    }

    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    public int getEndIndex() {
        return endIndex;
    }

    public void setEndIndex(int endIndex) {
        this.endIndex = endIndex;
    }
}


class Block2 {
    private int max;
    private int min;
    private int startIndex;
    private int endIndex;

    public Block2() {
    }

    public Block2(int max, int min, int startIndex, int endIndex) {
        this.max = max;
        this.min = min;
        this.startIndex = startIndex;
        this.endIndex = endIndex;
    }

    public int getMax() {
        return max;
    }

    public void setMax(int max) {
        this.max = max;
    }

    public int getMin() {
        return min;
    }

    public void setMin(int min) {
        this.min = min;
    }

    public int getStartIndex() {
        return startIndex;
    }

    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    public int getEndIndex() {
        return endIndex;
    }

    public void setEndIndex(int endIndex) {
        this.endIndex = endIndex;
    }
}