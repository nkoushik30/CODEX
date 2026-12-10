import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Immutable lowercase ASCII multi-pattern automaton; duplicates retain pattern IDs; untested generation. */
public final class AhoCorasick {
    private static final class State {final int[] next=new int[26];final List<Integer> output=new ArrayList<>();int fail,outLink=-1;State(){Arrays.fill(next,-1);}}
    public record Match(int pattern,int from,int to) { }
    private final List<State> states=new ArrayList<>();private final int[] lengths;
    private static void letters(String value){for(int i=0;i<value.length();i++)if(value.charAt(i)<'a'||value.charAt(i)>'z')throw new IllegalArgumentException("lowercase ASCII required");}
    public AhoCorasick(List<String> patterns){states.add(new State());lengths=new int[patterns.size()];for(int id=0;id<patterns.size();id++){String pattern=patterns.get(id);letters(pattern);if(pattern.isEmpty())throw new IllegalArgumentException("nonempty patterns required");lengths[id]=pattern.length();int at=0;for(int i=0;i<pattern.length();i++){int c=pattern.charAt(i)-'a';if(states.get(at).next[c]<0){states.get(at).next[c]=states.size();states.add(new State());}at=states.get(at).next[c];}states.get(at).output.add(id);}ArrayDeque<Integer> queue=new ArrayDeque<>();for(int c=0;c<26;c++){int child=states.get(0).next[c];if(child<0)states.get(0).next[c]=0;else{states.get(child).fail=0;queue.add(child);}}while(!queue.isEmpty()){int v=queue.remove();State state=states.get(v);for(int c=0;c<26;c++){int child=state.next[c];if(child<0)state.next[c]=states.get(state.fail).next[c];else{State next=states.get(child);next.fail=states.get(state.fail).next[c];State suffix=states.get(next.fail);next.outLink=suffix.output.isEmpty()?suffix.outLink:next.fail;queue.add(child);}}}}
    public List<Match> search(String text,int maxMatches){letters(text);if(maxMatches<0)throw new IllegalArgumentException("nonnegative result limit");List<Match> output=new ArrayList<>();int at=0;for(int i=0;i<text.length();i++){at=states.get(at).next[text.charAt(i)-'a'];for(int state=at;state>=0;state=states.get(state).outLink)for(int id:states.get(state).output){if(output.size()==maxMatches)throw new IllegalStateException("match output limit exhausted");output.add(new Match(id,i+1-lengths[id],i+1));}}return List.copyOf(output);}
    public static void main(String[] args){AhoCorasick search=new AhoCorasick(List.of("he","she","hers","his"));System.out.println(search.search("ushers",100));}
}
