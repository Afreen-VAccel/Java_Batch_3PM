 class practice{

     public void StringRev(){
     String str="Afreen";
     String rev="";
        for(int i=str.length()-1;i>=0;i--){
         rev=rev+str.charAt(i);
     }
 }

    public void countVowelsConstantsNumbers(){
        String str="Afreenfgdrte7656tfhjgkbnmjh79SAM".toLowerCase();
        int vowels=0,consonants=0,numbers=0;
        System.out.println(str);
        for(int i = 0; i < str.length(); i++){
            char ch=str.charAt(i);

                if(ch=='a' ||ch=='e' ||ch=='i' ||ch=='o' ||ch=='u' ){
                    System.out.println(ch);
                     vowels++;
                }

                else if(ch >= 'a' && ch <= 'z'){
                    consonants++;

                }
                else if(ch>='0' && ch<='9') {
                    System.out.println(ch);
                    numbers++;
                }

        }
        System.out.println("Vowels Count : "+vowels);
        System.out.println("consonants Count : "+consonants);
        System.out.println("numbers Count : "+numbers);

    }
     public static void main(String[] args) {
         practice obj= new practice();
         obj.StringRev();
         obj.countVowelsConstantsNumbers();
     }

 }
