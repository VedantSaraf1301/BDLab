import java.io.*;
import java.util.*;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapred.*;

public class reducer extends MapReduceBase implements Reducer<Text,IntWritable,Text,IntWritable>{
        public void reduce(Text s,Iterator<IntWritable> v,OutputCollector<Text,IntWritable> out
                ,Reporter r) throws IOException{
                int count = 0;
                while(v.hasNext()){
                        count++;
                        v.next();
                }

                out.collect(s,new IntWritable(count));
        }


}