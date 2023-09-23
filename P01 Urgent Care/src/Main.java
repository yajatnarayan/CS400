import java.lang.reflect.Array;
import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        String[] days = {"monday", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday"};
        String cipher = "eplxiuuynlozlrshw";
        String c2 = "epzlrshwnlozlrshw";
        char[] uppercaseAlphabet = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        ArrayList<String> found = new ArrayList<>();

        for(int i = 0; i < days.length; i++){
            for(int j = 0; j < days.length; j++){
                if((days[i] + days[j]).length() == cipher.length()){
                    System.out.println(days[i] + days[j] + " Found");
                    found.add(days[i] + days[j]);
                }
            }
        }
        for(int i = 0; i < found.size(); i++){
            String key = "";
            for(int j = 0; j < found.get(i).length(); j++){
                int mv = (int) cipher.charAt(j);
                int org = (int) found.get(i).charAt(j);

                int diff = mv - org;
                System.out.println(mv + " " + org + " " + diff);
                if(diff < 0){
                    key += uppercaseAlphabet[diff + 26];
                }else{
                    key += uppercaseAlphabet[diff];
                }
            }
            System.out.println(key + " : " + found.get(i));
        }
    }

}
