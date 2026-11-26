import java.io.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapred.*;

public class WCMapper extends MapReduceBase
implements Mapper<LongWritable, Text, Text, IntWritable> {

    public void map(LongWritable k, Text v,
        OutputCollector<Text, IntWritable> out,
        Reporter r) throws IOException {

        for(String w : v.toString().split("\\s+"))
            if(!w.isEmpty())
                out.collect(new Text(w), new IntWritable(1));
    }
}