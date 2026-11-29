import java.io.*;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapred.*;

public class NumReducer extends MapReduceBase
implements Reducer<Text, IntWritable, Text, IntWritable> {

    public void reduce(Text k, Iterator<IntWritable> v,
        OutputCollector<Text, IntWritable> out,
        Reporter r) throws IOException {

        int sum = 0;

        while(v.hasNext())
            sum += v.next().get();

        out.collect(k, new IntWritable(sum));
    }
}