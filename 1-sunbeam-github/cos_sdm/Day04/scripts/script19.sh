#!/bin/bash

#------------------------------
# Aim - Package installation script
#-------------------------------

packages=(ncal git vim gcc rename)

echo "updating sources list ...."
sudo apt-get update
if [ $? -ne 0 ]
then
	echo "sources list is not updated ???"
	exit
fi

echo "Sources list is updated !!!"

for pkg in ${packages[*]}
do
	echo "installing $pkg ...."
	sudo apt-get install $pkg
	if [ $? -ne 0 ]
	then
		echo "$pkg is not installed ???"
	fi
	echo "successfully installed $pkg !!!"
done





























