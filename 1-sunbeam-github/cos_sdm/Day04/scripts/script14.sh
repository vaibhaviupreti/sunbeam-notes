#!/bin/bash

#------------------------------
# Aim - Positional parameters
#-------------------------------

#	./script14.sh 10 A 3.142 sunbeam

#		$* - list of all positional parameters
#		$# - number of positional parameters
#		$i - ith positional parameter
#			$1 - 1st positional parameter : 10
#			$2 - 2nd positional parameter : A
#			$3 - 3rd positional parameter : 3.142
#			$4 - 4th positional parameter : sunbeam

#		$0 - name of script
#		$$ - PID of the shell

echo "All parameters : $*"
echo "No of parameters : $#"
echo "Name of script : $0"
echo "PID of shell process : $$"

echo "1st parameter : $1"
echo "2nd parameter : $2"
echo "3rd parameter : $3"
echo "4th parameter : $4"
































