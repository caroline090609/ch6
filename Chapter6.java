public class Chapter6 {
   public static void main(String[] args) {
       String message = "I have a pointer, I have a null";
       System.out.println(ppap(message));
       
       System.out.println(isPalindrome("racecar"));
       System.out.println(isPalindrome(",.:;()[]{}!@#$%^&* "));
       
       System.out.println(convertToBinary(10));
       
       System.out.println(pigLatin("car"));
       System.out.println(pigLatin("I love starcraft"));
       
       
       
       //String newSentence = reverseSentence("Hello my name is Inigo Montoya");
   }
   
   public static String ppap (String str) {
       String first;
       String second;
       int indexComma = str.indexOf(",");
       first = str.substring(9, indexComma);
       second = str.substring(indexComma + 11,indexComma + 12).toUpperCase() + str.substring(indexComma + 12);
       
       return "Uh! " + second + " " + first;
   }
   
   public static boolean isPalindrome(String str) {
       String result = "";
       for (int i = str.length() - 1; i >= 0; i--) {
           result += str.charAt(i);
       }
       return result.equals(str);
   }
   
   public static String convertToBinary(int num) {
       String result = "";
       int remainder;
       while(num!=0){
           remainder = num % 2;
           result = remainder + result;
           num = num / 2;
           
       }
       return result;
   }
   
   public static String pigLatin(String msg) {
       String result = "";
       if (msg.indexOf(" ") == -1) {
           result = msg.substring(1) + msg.charAt(0) + "ay";
       } else {
           int index;
           while (!msg.equals("")){
               index = msg.indexOf(" ");
               if (index == 1) {
                   result += msg.substring(0, 1) + " ";
                   msg = msg.substring(index + 1);
               } else {
                   if(index != -1){
                      
                      result += msg.substring(1,index) + msg.charAt(0) + "ay"+" ";
                      msg = msg.substring(index + 1); 
                   } else {
                      result += msg.substring(1)+ msg.charAt(0) + "ay";
                      msg = "";
                   }
                
               }
           }
       }
       return result;
   }
   
   
   //public static String reverseSentence(String sentence) {
       //String newSentence = "";
       
       //while (sentence.indexOf(" ") >= 0) {
           //int spaceIndex = sentence,indexOf(" ");
           //String word = sentence.substring(0, spaceIndex);
           //newSentence += reverseWord(word) + " ";
           //sentence = sentence.substring(spaceIndex + 1);
      // }
       
       //newSentence += reverseWord(sentence);
       
      // return newSentence;
  // }
}