# docker swarm

## swarm

```bash

# check if the current node is a part of a swarm
> docker system info | grep Swarm

# create/initialize a new swarm
> docker swarm init

# stop the swarm
> docker swarm leave --force

# create a token to add a worker to the swarm
> docker swarm join-token worker

# create a token to add a manager to the swarm
> docker swarm join-token manager

```

## node

```bash

# get the list of nodes
> docker node ls

# get details of selected node
> docker node inspect <node id>

# remove a node from swarm
> docker node rm <node id>

```

## service

- used to
  - manage the container lifecycle
  - load balance the requests

```bash

# get the list of services
> docker service ls

# create a service
# > docker service create --name <service name> <image name>
> docker service create --name httpd httpd

# parameters
# --replicas: desired count (no of containers need to maintain)
# -p: used for port forwarding

# get details of selected service
> docker service inspect <service name>

# get the list of containers managed by selected service
> docker service ps <service name>

# remove a selected service
> docker service rm <service name>

# scale (up/down) the service
# > docker service scale <service name>=<new desired count>
> docker service scale httpd=10

```

## linux

```bash

# run a command every after one second
# > watch -n 1 <command>
> watch -n 1 docker container ls -a

```
