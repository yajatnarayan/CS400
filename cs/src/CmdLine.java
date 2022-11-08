public class CmdLine {
    public static void main(String[] args) {
        String str = "";
        for ( String arg : args) {
            str = arg + str;
        }
        System.out.print( str);
    }
}