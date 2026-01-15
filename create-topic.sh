#!/usr/bin/env bash

docker exec -it -w /opt/kafka/bin broker ./kafka-topics.sh --create --topic order-events --bootstrap-server localhost:9092