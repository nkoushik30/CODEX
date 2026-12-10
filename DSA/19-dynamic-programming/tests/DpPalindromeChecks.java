import java.util.Random;

public final class DpPalindromeChecks {
    private static long checks;
    private static void check(boolean condition){checks++;if(!condition)throw new AssertionError("check "+checks);}
    private static boolean palindrome(String s,int from,int to){while(from<to)if(s.charAt(from++)!=s.charAt(to--))return false;return true;}
    private static int subsequence(String s){int best=0;for(int mask=0;mask<(1<<s.length());mask++)if(Integer.bitCount(mask)>best){char[] out=new char[Integer.bitCount(mask)];int at=0;for(int i=0;i<s.length();i++)if((mask&(1<<i))!=0)out[at++]=s.charAt(i);String chosen=new String(out);if(palindrome(chosen,0,chosen.length()-1))best=chosen.length();}return best;}
    private static int cuts(String s){if(s.isEmpty())return 0;int best=s.length()-1;for(int mask=0;mask<(1<<(s.length()-1));mask++){int start=0;boolean valid=true;for(int end=0;end<s.length();end++)if(end==s.length()-1||(mask&(1<<end))!=0){if(!palindrome(s,start,end)){valid=false;break;}start=end+1;}if(valid)best=Math.min(best,Integer.bitCount(mask));}return best;}
    public static void main(String[] args){Random random=new Random(1905);char[] alphabet={'a','b','c','\0','\uD83D','\uDE00'};for(int trial=0;trial<2400;trial++){char[] units=new char[random.nextInt(11)];for(int i=0;i<units.length;i++)units[i]=alphabet[random.nextInt(alphabet.length)];String text=new String(units);check(DpPalindromes.subsequenceLength(text)==subsequence(text));check(DpPalindromes.minimumCuts(text)==cuts(text));}check(DpPalindromes.subsequenceLength("a".repeat(1413))==1413);check(DpPalindromes.minimumCuts("a".repeat(1413))==0);check(DpPalindromes.subsequenceLength("\uD83D\uDE00")==1);check(DpPalindromes.minimumCuts("\uD83D\uDE00")==1);boolean limit=false;try{DpPalindromes.minimumCuts("a".repeat(1414));}catch(IllegalStateException expected){limit=true;}check(limit);System.out.println("Palindrome DP subsequence-mask / partition-cut-mask checks passed: "+checks);}
}
