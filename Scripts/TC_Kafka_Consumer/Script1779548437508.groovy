import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.common.serialization.StringDeserializer

import java.time.Duration
import java.util.Collections
import java.util.Properties

println("START KAFKA CONSUMER TEST")

Properties props = new Properties()

props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092")
props.put(ConsumerConfig.GROUP_ID_CONFIG, "katalon-group")
props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName())
props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName())
props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest")

KafkaConsumer<String, String> consumer =
	new KafkaConsumer<>(props)

consumer.subscribe(Collections.singletonList("user-topic"))

println("Waiting message from Kafka topic...")

Thread.sleep(5000)

ConsumerRecords<String, String> records =
	consumer.poll(Duration.ofSeconds(15))

println("TOTAL RECORDS:")
println(records.count())

for (record in records) {

	println("MESSAGE RECEIVED:")
	println(record.value())
}

consumer.close()

println("KAFKA TEST FINISHED")