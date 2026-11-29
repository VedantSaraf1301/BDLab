import java.io.*;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapred.*;

public class mapper extends MapReduceBase implements Mapper<LongWritable,Text,Text,IntWritable>{
        public void map(LongWritable k,Text v,OutputCollector<Text,IntWritable> out,Reporter r) throws IOException{
                for(String s : v.toString().split("\\s+")){
                        if(!s.isEmpty()) out.collect(new Text(s),new IntWritable(1));
                }
        }
}