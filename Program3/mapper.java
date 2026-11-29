import java.io.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapred.*;

public class EmpMapper extends MapReduceBase
implements Mapper<LongWritable, Text, Text, IntWritable> {

    public void map(LongWritable k, Text v,
        OutputCollector<Text, IntWritable> out,
        Reporter r) throws IOException {

        String[] s = v.toString().split(",");
        int salary = Integer.parseInt(s[3]);
        String gender = s[2];

        out.collect(new Text(gender), new IntWritable(salary));
    }
}