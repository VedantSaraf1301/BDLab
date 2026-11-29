import java.io.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapred.*;

public class NumMapper extends MapReduceBase
implements Mapper<LongWritable, Text, Text, IntWritable> {

    public void map(LongWritable k, Text v,
        OutputCollector<Text, IntWritable> out,
        Reporter r) throws IOException {

        for(String s : v.toString().split("\\s+")) {
            if(s.isEmpty()) continue;

            int n = Integer.parseInt(s);

            out.collect(new Text("Sum"), new IntWritable(n));

            if(n % 2 == 0)
                out.collect(new Text("Even"), new IntWritable(1));
            else
                out.collect(new Text("Odd"), new IntWritable(1));
        }
    }
}