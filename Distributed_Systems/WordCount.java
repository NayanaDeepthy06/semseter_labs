
import java.io.*;
import java.util.*;
import org.apache.hadoop.conf.*;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.hadoop.mapreduce.lib.input.*;
import org.apache.hadoop.mapreduce.lib.output.*;

public class WordCount {

    // MAPPER: Emits each word with 1
    public static class MapperClass
    extends Mapper<Object, Text, Text, IntWritable> {

        public void map(Object key, Text value, Context c)
        throws IOException, InterruptedException {

            StringTokenizer st = new StringTokenizer(value.toString());

            while (st.hasMoreTokens()) {
                String word = st.nextToken().toLowerCase();
                c.write(new Text(word), new IntWritable(1));
            }
        }
    }

    // REDUCER: Adds the count of each word
    public static class ReducerClass
    extends Reducer<Text, IntWritable, Text, IntWritable> {

        public void reduce(Text key, Iterable<IntWritable> values,
        Context c) throws IOException, InterruptedException {

            int sum = 0;

            for (IntWritable v : values) {
                sum = sum + v.get();
            }

            c.write(key, new IntWritable(sum));
        }
    }

    // DRIVER: Runs the MapReduce job
    public static void main(String[] args) throws Exception {

        Job job = Job.getInstance(new Configuration());

        job.setJarByClass(WordCount.class);
        job.setMapperClass(MapperClass.class);
        job.setReducerClass(ReducerClass.class);

        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);

        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        job.waitForCompletion(true);
    }
}

