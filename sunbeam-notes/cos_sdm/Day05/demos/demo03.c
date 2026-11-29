#include<stdio.h>
#include<unistd.h>

int main(void)
{
	printf("program started !!!\n");
	int ret = fork();
	if(ret == 0)
	{
		// child process
		for(int i = 0 ; i < 15 ; i++){
			printf("child : i = %d\n", i);
			sleep(1);
		}
	}
	else
	{
		// parent process 
		for(int i = 15 ; i > 0 ; i--){
			printf("parent : i = %d\n", i);
			sleep(1);
		}
	}
	printf("program finsihed !!!\n");
	return 0;
}







