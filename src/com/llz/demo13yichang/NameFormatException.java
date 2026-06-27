package com.llz.demo13yichang;

public class NameFormatException extends RuntimeException {
    // NameFormat:当前异常的名字，表示姓名格式化问题
    //Exception：表示当前是一个异常类

    //继承
    //运行时：RuntimeException  表示由于参数错误而导致的问题
    //编译时：Exception 提醒程序员检查本地信息

    public NameFormatException() {
    }

    public NameFormatException(String message) {
        super(message);
    }
}
