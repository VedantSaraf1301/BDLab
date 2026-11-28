from pyspark import SparkContext

sc = SparkContext("local", "Weather")

data = sc.textFile("input.txt")

data = data.map(lambda x: x.split())

data = data.filter(lambda x: x[1] == "2010")

maximum = data.max(key=lambda x: float(x[2]))
minimum = data.min(key=lambda x: float(x[2]))

print("Maximum Temperature:", maximum)
print("Minimum Temperature:", minimum)

sc.stop()