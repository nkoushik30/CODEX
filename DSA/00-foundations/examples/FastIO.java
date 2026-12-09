import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

/** Buffered ASCII decimal parser; deliberately rejects non-ASCII digits and malformed tokens. */
public final class FastIO {
    private FastIO() { }
    public static final class Reader {
        private final InputStream input;
        private final byte[] buffer=new byte[4096];
        private int position,length;
        public Reader(InputStream input){this.input=java.util.Objects.requireNonNull(input);}
        private int read() throws IOException {
            if(length<0)return -1;
            if(position==length){do{length=input.read(buffer);}while(length==0);position=0;if(length<0)return -1;}
            return buffer[position++]&0xff;
        }
        private static boolean whitespace(int c){return c==32||(c>=9&&c<=13);}
        public long nextLong() throws IOException {
            int c;do{c=read();}while(c>=0&&whitespace(c));
            if(c<0)throw new EOFException("no token");
            boolean negative=c=='-';if(negative||c=='+')c=read();
            if(c<'0'||c>'9')throw new NumberFormatException("expected decimal digits");
            long limit=negative?Long.MIN_VALUE:-Long.MAX_VALUE,result=0,multiplyLimit=limit/10;
            while(c>=0&&!whitespace(c)){
                if(c<'0'||c>'9')throw new NumberFormatException("invalid decimal token");
                int digit=c-'0';
                if(result<multiplyLimit)throw new NumberFormatException("long overflow");
                result*=10;
                if(result<limit+digit)throw new NumberFormatException("long overflow");
                result-=digit;c=read();
            }
            return negative?result:-result;
        }
        public int nextInt() throws IOException {
            long value=nextLong();if(value<Integer.MIN_VALUE||value>Integer.MAX_VALUE)throw new NumberFormatException("int overflow");return (int)value;
        }
    }
    public static void main(String[] args) throws IOException {
        InputStream input=args.length>0&&args[0].equals("--stdin")?System.in:
            new ByteArrayInputStream("5 1 2 -3 4 5\n".getBytes(StandardCharsets.US_ASCII));
        Reader reader=new Reader(input);int count=reader.nextInt();if(count<0)throw new IllegalArgumentException("negative count");
        long sum=0;for(int i=0;i<count;i++)sum=Math.addExact(sum,reader.nextLong());
        BufferedWriter output=new BufferedWriter(new OutputStreamWriter(System.out,StandardCharsets.UTF_8));
        output.write(Long.toString(sum));output.newLine();output.flush();
    }
}
