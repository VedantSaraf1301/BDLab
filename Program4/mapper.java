import java.io.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapred.*;

public class TitanicMapper extends MapReduceBase
implements Mapper<LongWritable, Text, Text, IntWritable> {

    public void map(LongWritable k, Text v,
        OutputCollector<Text, IntWritable> out,
        Reporter r) throws IOException {

        String[] s = v.toString().split(",");

        int survived = Integer.parseInt(s[1]);
        String pclass = s[2];
        String gender = s[3];
        int age = Integer.parseInt(s[4]);

        if(survived == 0)
            out.collect(new Text(gender), new IntWritable(age));
        else
            out.collect(new Text("Class" + pclass), new IntWritable(1));
    }
}