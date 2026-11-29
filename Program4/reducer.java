import java.io.*;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapred.*;

public class TitanicReducer extends MapReduceBase
implements Reducer<Text, IntWritable, Text, Text> {

    public void reduce(Text k, Iterator<IntWritable> v,
        OutputCollector<Text, Text> out,
        Reporter r) throws IOException {

        int sum = 0, count = 0;

        while(v.hasNext()) {
            sum += v.next().get();
            count++;
        }

        if(k.toString().startsWith("Class"))
            out.collect(k, new Text("" + sum));
        else
            out.collect(k, new Text("" + (double) sum/count));
    }
}