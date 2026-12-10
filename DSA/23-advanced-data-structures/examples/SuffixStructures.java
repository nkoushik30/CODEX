import java.util.*;

/** UTF-16 code-unit suffix structures, not Unicode code-point indexing.
 * Generated without execution checks. Inputs/returned indices use String indices.
 */
public final class SuffixStructures {
    private SuffixStructures() { }
    /** Prefix doubling, comparison sorting: O(n log² n), O(n) auxiliary storage. */
    public static int[] suffixArray(String s) {
        int n=s.length();if(n>200_000)throw new IllegalArgumentException("size cap");
        Integer[] order=new Integer[n];int[] rank=new int[n];
        for(int i=0;i<n;i++){order[i]=i;rank[i]=s.charAt(i);}
        for(int step=1;step<n;step*=2){
            final int k=step;final int[] prev=rank;
            Arrays.sort(order,(a,b)->{int c=Integer.compare(prev[a],prev[b]);return c!=0?c:Integer.compare(a+k<n?prev[a+k]:-1,b+k<n?prev[b+k]:-1);});
            int[] next=new int[n];
            for(int i=1;i<n;i++){int a=order[i-1],b=order[i];boolean same=prev[a]==prev[b]&&(a+k<n?prev[a+k]:-1)==(b+k<n?prev[b+k]:-1);next[b]=next[a]+(same?0:1);}
            rank=next;if(rank[order[n-1]]==n-1)break;
        }
        int[] result=new int[n];for(int i=0;i<n;i++)result[i]=order[i];return result;
    }
    /** lcp[i] compares suffixes sa[i-1] and sa[i]; lcp[0]=0. Requires a valid SA. */
    public static int[] lcp(String s,int[] sa) {
        int n=s.length();if(sa.length!=n)throw new IllegalArgumentException("length");int[] inv=new int[n],lcp=new int[n];boolean[] seen=new boolean[n];
        for(int i=0;i<n;i++){int p=sa[i];if(p<0||p>=n||seen[p])throw new IllegalArgumentException("permutation");seen[p]=true;inv[p]=i;}
        int h=0;for(int p=0;p<n;p++){int at=inv[p];if(at==0){h=0;continue;}int q=sa[at-1];while(p+h<n&&q+h<n&&s.charAt(p+h)==s.charAt(q+h))h++;lcp[at]=h;if(h>0)h--;}
        return lcp;
    }
    private static int comparePrefix(String s,int start,String pattern){int i=0;while(start+i<s.length()&&i<pattern.length()){int c=Character.compare(s.charAt(start+i),pattern.charAt(i));if(c!=0)return c;i++;}return i==pattern.length()?0:-1;}
    /** Includes only nonempty suffix positions 0..n-1. Empty pattern matches n suffixes. */
    public static int count(String s,int[] sa,String pattern) {
        int lo=0,hi=sa.length;
        while(lo<hi){int m=(lo+hi)>>>1;if(comparePrefix(s,sa[m],pattern)<0)lo=m+1;else hi=m;}
        int first=lo;hi=sa.length;
        while(lo<hi){int m=(lo+hi)>>>1;if(comparePrefix(s,sa[m],pattern)<=0)lo=m+1;else hi=m;}
        return lo-first;
    }
    /** Compressed suffix trie (suffix tree) via naive suffix insertion, NOT Ukkonen.
     * Edge labels reference the original string, avoiding copied substrings.
     * Empty suffix is stored as a terminal root; suffixes ending inside an edge split it.
     */
    public static final class SuffixTree {
        private static final class Vertex {
            int start,end;boolean terminal;final TreeMap<Character,Vertex> next=new TreeMap<>();
            Vertex(int start,int end,boolean terminal){this.start=start;this.end=end;this.terminal=terminal;}
        }
        private final String text;private final Vertex root=new Vertex(0,0,true);
        public SuffixTree(String text){if(text.length()>5_000)throw new IllegalArgumentException("quadratic construction cap");this.text=text;for(int i=0;i<text.length();i++)insert(i);}
        private void insert(int pos) {
            Vertex node=root;int n=text.length();
            while(pos<n){char key=text.charAt(pos);Vertex edge=node.next.get(key);
                if(edge==null){node.next.put(key,new Vertex(pos,n,true));return;}
                int j=edge.start,p=pos;while(j<edge.end&&p<n&&text.charAt(j)==text.charAt(p)){j++;p++;}
                if(j==edge.end){node=edge;pos=p;continue;}
                Vertex split=new Vertex(edge.start,j,p==n);node.next.put(key,split);
                edge.start=j;split.next.put(text.charAt(j),edge);
                if(p<n)split.next.put(text.charAt(p),new Vertex(p,n,true));
                return;
            }
            node.terminal=true;
        }
        private boolean match(String pattern,boolean suffix) {
            if(pattern.isEmpty())return true;Vertex node=root;int p=0;
            while(p<pattern.length()){
                Vertex edge=node.next.get(pattern.charAt(p));if(edge==null)return false;
                int j=edge.start;while(j<edge.end&&p<pattern.length()){if(text.charAt(j++)!=pattern.charAt(p++))return false;}
                if(p==pattern.length())return !suffix||(j==edge.end&&edge.terminal);
                node=edge;
            }
            return !suffix||node.terminal;
        }
        public boolean contains(String pattern){return match(pattern,false);}
        public boolean isSuffix(String pattern){return match(pattern,true);}
    }
    /** Suffix automaton. TreeMap transitions cost O(log alphabet), not O(1).
     * Each state represents an end-position equivalence class. Clones start with 0 occurrences.
     */
    public static final class Automaton {
        private static final class State {
            int len,link=-1;long count;final TreeMap<Character,Integer> next=new TreeMap<>();
        }
        private final ArrayList<State> states=new ArrayList<>();private int last;
        public Automaton(String text){if(text.length()>200_000)throw new IllegalArgumentException("size cap");states.add(new State());for(int i=0;i<text.length();i++)extend(text.charAt(i));propagate();}
        private int fresh(){states.add(new State());return states.size()-1;}
        private void extend(char c) {
            int cur=fresh();State current=states.get(cur);current.len=states.get(last).len+1;current.count=1;int p=last;
            while(p!=-1&&!states.get(p).next.containsKey(c)){states.get(p).next.put(c,cur);p=states.get(p).link;}
            if(p==-1)current.link=0;
            else{int q=states.get(p).next.get(c);if(states.get(p).len+1==states.get(q).len)current.link=q;
                else{int clone=fresh();State copy=states.get(clone),original=states.get(q);copy.len=states.get(p).len+1;copy.link=original.link;copy.next.putAll(original.next);
                    while(p!=-1&&Objects.equals(states.get(p).next.get(c),q)){states.get(p).next.put(c,clone);p=states.get(p).link;}
                    original.link=current.link=clone;
                }
            }
            last=cur;
        }
        private void propagate(){int max=states.get(last).len;int[] freq=new int[max+1],order=new int[states.size()];for(State s:states)freq[s.len]++;for(int i=1;i<freq.length;i++)freq[i]+=freq[i-1];for(int i=states.size()-1;i>=0;i--)order[--freq[states.get(i).len]]=i;for(int i=order.length-1;i>0;i--){State s=states.get(order[i]);states.get(s.link).count+=s.count;}}
        public boolean contains(String pattern){return state(pattern)>=0;}
        private int state(String pattern){int v=0;for(int i=0;i<pattern.length();i++){Integer next=states.get(v).next.get(pattern.charAt(i));if(next==null)return -1;v=next;}return v;}
        /** Empty pattern has n+1 boundary occurrences, unlike nonempty-SA count semantics. */
        public long occurrences(String pattern){if(pattern.isEmpty())return (long)states.get(last).len+1;int v=state(pattern);return v<0?0:states.get(v).count;}
        public long distinctSubstrings(){long total=0;for(int i=1;i<states.size();i++){State s=states.get(i);total+=s.len-states.get(s.link).len;}return total;}
    }
    public static void main(String[] args){String s="banana";int[] sa=suffixArray(s);System.out.println(Arrays.toString(sa));System.out.println(Arrays.toString(lcp(s,sa)));System.out.println(count(s,sa,"ana"));SuffixTree tree=new SuffixTree(s);System.out.println(tree.contains("nan")+" "+tree.isSuffix("ana"));Automaton sam=new Automaton(s);System.out.println(sam.occurrences("ana")+" "+sam.distinctSubstrings());}
}
