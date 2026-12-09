import java.util.*;
public final class Solution {
public int findKthLargest(int[] nums,int k){return kth(nums,k,true);}
    private static int kth(int[] values,int k,boolean largest){
        if(k<=0||k>values.length)throw new IllegalArgumentException("rank1..n");Engine candidates=new Engine(!largest);
        for(int value:values){if(candidates.size()<k)candidates.add(value);else if(largest?value>candidates.peek().orElseThrow():value<candidates.peek().orElseThrow())candidates.replaceRoot(value);}return candidates.peek().orElseThrow();
    }
private static final class Engine {
    private int[] data;
    private int size;
    private final boolean maximum;
    public Engine(boolean maximum){this.data=new int[0];this.maximum=maximum;}
    /** Copy and bottom-up heapify in O(n); input is unchanged. */
    public Engine(int[] values,boolean maximum){data=values.clone();size=data.length;this.maximum=maximum;for(int i=size/2-1;i>=0;i--)down(i);}
    private boolean better(int a,int b){return maximum?a>b:a<b;}
    private void swap(int a,int b){int value=data[a];data[a]=data[b];data[b]=value;}
    private void up(int index){while(index>0){int parent=(index-1)/2;if(!better(data[index],data[parent]))break;swap(index,parent);index=parent;}}
    private void down(int index){while(index<size/2){int child=2*index+1;if(child+1<size&&better(data[child+1],data[child]))child++;if(!better(data[child],data[index]))break;swap(index,child);index=child;}}
    public int size(){return size;}
    public void add(int value){if(size==data.length){int capacity=(int)Math.min(Integer.MAX_VALUE,Math.max(1L,2L*data.length));if(capacity==data.length)throw new IllegalStateException("array capacity exhausted");data=Arrays.copyOf(data,capacity);}data[size]=value;up(size);size++;}
    public OptionalInt peek(){return size==0?OptionalInt.empty():OptionalInt.of(data[0]);}
    public OptionalInt poll(){return size==0?OptionalInt.empty():OptionalInt.of(removeAt(0));}
    /** Index is a current physical heap slot, not sorted rank. */
    public int removeAt(int index){if(index<0||index>=size)throw new IllegalArgumentException("invalid index");int removed=data[index],last=data[--size];if(index<size){data[index]=last;if(index>0&&better(last,data[(index-1)/2]))up(index);else down(index);}return removed;}
    public int replaceRoot(int value){if(size==0)throw new NoSuchElementException();int old=data[0];data[0]=value;down(0);return old;}
    public int[] snapshot(){return Arrays.copyOf(data,size);}
    public boolean valid(){for(int i=1;i<size;i++)if(better(data[i],data[(i-1)/2]))return false;return true;}
    /** Heap-output baseline: O(nlog n)time/O(n)heap+output; canonical in-place sort is Chapter08. */
    public static int[] sortedCopy(int[] values){Engine heap=new Engine(values,true);int[] answer=new int[values.length];for(int i=answer.length-1;i>=0;i--)answer[i]=heap.poll().orElseThrow();return answer;}
}

}
