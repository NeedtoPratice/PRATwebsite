#!/usr/bin/env bash

set -e

if ! command -v javac >/dev/null 2>&1; then
	echo "Installing JDK..."

	mkdir -p "$HOME/jdk"

	curl -fL \
		"https://api.adoptium.net/v3/binary/latest/25/ga/linux/x64/jdk/hotspot/normal/eclipse" \
		-o /tmp/jdk.tar.gz

	tar -xzf /tmp/jdk.tar.gz \
		-C "$HOME/jdk" --strip-components=1

	export JAVA_HOME="$HOME/jdk"
	export PATH="$JAVA_HOME/bin:$PATH"
fi

java -version

./mvnw package
