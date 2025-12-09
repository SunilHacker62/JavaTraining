package ThrowAndThrows;

class Demo1 {

    public void method1() throws Exception {
        System.out.println("Inside method1()");
        method2();   // calling another method
        System.out.println("End of method1()");
    }

    public void method2() throws Exception {
        System.out.println("Inside method2()");
        method3();   // calling another method
        System.out.println("End of method2()");
    }

    public void method3() throws Exception {
        System.out.println("Inside method3()");
        throw new Exception("Error occurred in method3!"); // throwing exception
    }
}



