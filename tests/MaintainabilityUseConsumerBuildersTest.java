public class MaintainabilityUseConsumerBuildersTest {
    static class MyObject {
        void setA(int a) {}
        void setB(int b) {}
        void setC(int c) {}
    }
    public static void main(String[] args) {
        MyObject obj = new MyObject();
        obj.setA(1);
        obj.setB(2);
        obj.setC(3);
    }
}
