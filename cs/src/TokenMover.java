
/**
 * 
 */
public class TokenMover {
   
   /** 
    * This method returns the index of the first instance of the delimiter,
    * or -1 if it is not found.
    * 
    * Example: delimiter ',' and input "one,two,three".toCharArray() should
    * return 3.
    * 
    * @param   delimiter  a character to split the string with
    * @param   input      a character array
    * @return  int        the index of the first occurence of the delimiter
    */
   public static int firstDelimiterIndex(char delimiter, char[] input) {
      for(int i = 0; i< input.length; i++){
         if(input[i] == delimiter){
            return i;
         }
      }
      return -1;
   }

   /** 
    * Reorder char[] input by moving the first token to the end of the array.
    * This method should return the array after modifying it. Hint:
    * use firstDelimiterIndex() to find the index of the array you need to be
    * considering.
    * 
    * Example: delimiter ',' and input "one,two,three".toCharArray() should
    * return "two,three,one"
    * 
    * @param   delimiter     a character to split the string with
    * @param   input         a character array
    * @return  char[] input  the modified character array
    */
   public static char[] moveFirstToken(char delimiter, char[] input) {
      char[] chars = new char[input.length];
      int counter = 0;
      if(firstDelimiterIndex(delimiter, input) == input.length - 1){
         chars[0] += delimiter;
         for(int i = 0; i< firstDelimiterIndex(delimiter, input); i++){
            chars[i+1] += input[i];
         }
      }else{
         for(int i = firstDelimiterIndex(delimiter, input) + 1; i< input.length; i++){
            chars[counter] += input[i];
            counter ++;
            if(i == input.length - 1){
               chars[counter] += delimiter;
               counter++;
            }
         }
         for(int i = 0; i< firstDelimiterIndex(delimiter, input); i++){
            chars[counter + i] += input[i];
         }
      }



      return chars;
   }

   /** 
    * The main method. Tests for moveFirstToken() should go here.
    * 
    * @param   args  unused   
    */
   public static void main(String[] args) {
      String s1 = "a,comma,separated,list";
      System.out.println("Expected: comma,separated,list,a");
      System.out.print("Actual: ");
      System.out.println(moveFirstToken(',', s1.toCharArray()));

      // add at least two more tests here
   }
}
