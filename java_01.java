public class java_01 {
    float a;
    float b;
    public static void main(String[] args){
        System.out.println("Hello World !");
        java_01 java_01 = new java_01();
        float result = java_01.sum(90, 90);
        System.out.println(result);
    }
    public float sum(int a, int b){
        return a+b;
    }
}