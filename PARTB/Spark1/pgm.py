from pyspark import SparkContext

sc = SparkContext("local", "WordLength")

data = sc.textFile("input.txt")

print("Number of lines:", data.count())

words = data.flatMap(lambda x: x.split())

result = words.map(lambda x: (x, len(x)))

print(result.collect())

sc.stop()