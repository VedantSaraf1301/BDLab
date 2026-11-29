import java.io.*;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapred.*;

public class EmpReducer extends MapReduceBase
implements Reducer<Text, IntWritable, Text, Text> {

    public void reduce(Text k, Iterator<IntWritable> v,
        OutputCollector<Text, Text> out,
        Reporter r) throws IOException {

        int sum = 0, count = 0;

        while(v.hasNext()) {
            sum += v.next().get();
            count++;
        }

        double avg = (double) sum / count;

        out.collect(k, new Text("Count: " + count
            + " Avg Salary: " + avg));
    }
}