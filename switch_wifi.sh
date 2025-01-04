#!/bin/bash

set -x

# Define the network credentials
NETWORK_NAME=`cat $1 | head -1`
NETWORK_PASSWORD=`cat $1 | tail -1`

# Disconnect from current network
networksetup -setairportpower en0 off
networksetup -setairportpower en0 on

while true
do
# Connect to the specified network
networksetup -setairportnetwork en0 $NETWORK_NAME $NETWORK_PASSWORD

# Check if the connection was successful
CONNECTED=$(networksetup -getairportnetwork en0 | grep $NETWORK_NAME)

if [[ $CONNECTED == *$NETWORK_NAME* ]]; then
    echo "Connected to $NETWORK_NAME"
    sleep 10
    exit 0
else
    echo "Failed to connect to $NETWORK_NAME"
fi

done
