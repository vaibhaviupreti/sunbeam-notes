#include<stdio.h>
#include<unistd.h>

int main(void)
{
	printf("program started !!!\n");
	int ret = fork();
	if(ret == 0)
	{
		// child process
		printf("child : ret = %d\n", ret);
	}
	else
	{
		// parent process 
		printf("parent : ret = %d\n", ret);
	}
	printf("program finsihed !!!\n");
	return 0;
}
