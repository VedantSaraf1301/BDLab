import org.apache.hadoop.io.*;
import org.apache.hadoop.mapred.*;
import org.apache.hadoop.fs.*;

public class Driver {
    public static void main(String[] args) throws Exception {

        JobConf c = new JobConf(Driver.class);

        c.setMapperClass(NumMapper.class);
        c.setReducerClass(NumReducer.class);

        c.setOutputKeyClass(Text.class);
        c.setOutputValueClass(IntWritable.class);

        FileInputFormat.setInputPaths(c, new Path(args[0]));
        FileOutputFormat.setOutputPath(c, new Path(args[1]));

        JobClient.runJob(c);
    }
}