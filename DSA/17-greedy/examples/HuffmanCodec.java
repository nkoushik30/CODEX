import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

/** Byte alphabet, explicit textual bits (not a binary file format), immutable reusable model. */
public final class HuffmanCodec {
    private static final class Node {
        final int symbol,minimum;final BigInteger frequency;final Node left,right;
        Node(int symbol,BigInteger frequency){this.symbol=symbol;this.minimum=symbol;this.frequency=frequency;left=null;right=null;}
        Node(Node left,Node right){symbol=-1;minimum=Math.min(left.minimum,right.minimum);frequency=left.frequency.add(right.frequency);this.left=left;this.right=right;}
        boolean leaf(){return symbol>=0;}
    }
    private record Frame(Node node,String prefix) { }
    private final Node root;
    private final String[] codes=new String[256];
    private final BigInteger weightedBits;
    public HuffmanCodec(long[] frequencies){if(frequencies.length!=256)throw new IllegalArgumentException("256 frequencies required");PriorityQueue<Node> queue=new PriorityQueue<>(Comparator.comparing((Node n)->n.frequency).thenComparingInt(n->n.minimum));for(int i=0;i<256;i++){if(frequencies[i]<0)throw new IllegalArgumentException("nonnegative frequency");if(frequencies[i]>0)queue.add(new Node(i,BigInteger.valueOf(frequencies[i])));}while(queue.size()>1){Node left=queue.remove(),right=queue.remove();queue.add(new Node(left,right));}root=queue.poll();BigInteger bits=BigInteger.ZERO;if(root!=null){ArrayDeque<Frame> work=new ArrayDeque<>();work.push(new Frame(root,""));while(!work.isEmpty()){Frame f=work.pop();Node node=f.node();if(node.leaf()){String code=f.prefix().isEmpty()?"0":f.prefix();codes[node.symbol]=code;bits=bits.add(node.frequency.multiply(BigInteger.valueOf(code.length())));}else{work.push(new Frame(node.right,f.prefix()+"1"));work.push(new Frame(node.left,f.prefix()+"0"));}}}weightedBits=bits;}
    public static HuffmanCodec train(byte[] input){long[] frequency=new long[256];for(byte b:input)frequency[b&255]++;return new HuffmanCodec(frequency);}
    /** Independent code table snapshot, null means absent symbol. */
    public String[] codes(){return codes.clone();}
    public BigInteger weightedBits(){return weightedBits;}
    public String encode(byte[] input){StringBuilder result=new StringBuilder();for(byte value:input){String code=codes[value&255];if(code==null)throw new IllegalArgumentException("symbol absent from model");if((long)result.length()+code.length()>Integer.MAX_VALUE)throw new IllegalStateException("textual encoding too large");result.append(code);}return result.toString();}
    public byte[] decode(String bits,int maxDecoded){if(maxDecoded<0)throw new IllegalArgumentException("nonnegative output limit");if(root==null){if(!bits.isEmpty())throw new IllegalArgumentException("empty model cannot decode bits");return new byte[0];}byte[] output=new byte[Math.min(32,maxDecoded)];int size=0;Node node=root;for(int i=0;i<bits.length();i++){char bit=bits.charAt(i);if(bit!='0'&&bit!='1')throw new IllegalArgumentException("binary text required");if(root.leaf()){if(bit!='0')throw new IllegalArgumentException("single-symbol code is0");}else node=bit=='0'?node.left:node.right;if(node.leaf()){if(size==maxDecoded)throw new IllegalStateException("decoded result limit exceeded");if(size==output.length){int capacity=(int)Math.min((long)maxDecoded,Math.max(1L,2L*output.length));output=Arrays.copyOf(output,capacity);}output[size++]=(byte)node.symbol;node=root;}}if(node!=root)throw new IllegalArgumentException("incomplete final code");return Arrays.copyOf(output,size);}
    public static void main(String[] args){long[] frequencies=new long[256];frequencies['A']=5;frequencies['B']=2;frequencies['C']=1;HuffmanCodec codec=new HuffmanCodec(frequencies);System.out.println(codec.codes()['A']+" "+codec.codes()['B']+" "+codec.codes()['C']);System.out.println(codec.weightedBits());System.out.println(codec.encode(new byte[]{'A','B','C','A'}));System.out.println(Arrays.toString(codec.decode("101001",4)));}
}
