# kubernetes

## minikube

### installation

```bash

# macOS with arm64
> curl -LO https://github.com/kubernetes/minikube/releases/latest/download/minikube-darwin-arm64
> sudo install minikube-darwin-arm64 /usr/local/bin/minikube

# macOS with intel
> curl -LO https://github.com/kubernetes/minikube/releases/latest/download/minikube-darwin-amd64
> sudo install minikube-darwin-amd64 /usr/local/bin/minikube

# windows
> winget install Kubernetes.minikube
# or
> choco install minikube

# linux
> curl -LO https://github.com/kubernetes/minikube/releases/latest/download/minikube-linux-amd64
> sudo install minikube-linux-amd64 /usr/local/bin/minikube && rm minikube-linux-amd64

```

### configuration

```bash

# check the cluster status
> minikube status

# start the cluster
# download all the required components for starting the cluster
> minikube start

# stop the cluster
> minikube stop

# delete the cluster info
> minikube delete

# ssh into the minikube virtual machine
> minikube ssh

# open the control panel dashboard
> minikube dashboard

# add the following line to ~/.bashrc
> alias kubectl="minikube kubectl --"
# restart the terminal or execute the following command
> source ~/.bashrc

# expose a service for outside access
# > minikube service <service name>

```

## generic kubernetes commands

```bash

# get the list of objects
> docker <object> ls
> kubectl get <object>

# get the list of all type of objects
> kubectl get all

# get details of selected object
> docker <object> inspect <object name or id>
> kubectl describe <object> <object name>

# delete a selected object
> docker <object> rm <object name or id>
> kubectl delete <object> <object name>

# create an object using yaml file
# -f: file name
> kubectl create -f <yaml file name>

# update an object with new or updated yaml file
> kubectl apply -f <yaml file name>

```

## namespace

```bash

# get the list of namespaces
> kubectl get namespaces

# create a namespace
# > kubectl create namespace <namespace name>
> kubectl create namespace ecommerce

# get details of selected namespace
# > kubectl describe namespace <namespace name>
> kubectl describe namespace ecommerce

# delete selected namespace
# this command also will delete all the objects within the namespace
# > kubectl delete namespace <namespace name>
> kubectl delete namespace ecommerce

```

## pods

```bash

# get the list of pods
> kubectl get pods

# get the list of pods with wide options
> kubectl get pods -o wide

# create a pod using yaml file
# > kubectl create -f <yaml file name>

# get detail of selected pod
# > kubectl describe pod <pod name>

# delete a pod
# > kubectl delete pod <pod name>

```

## replica sets

```bash

# get the list of replica sets
> kubectl get replicasets

# create a new replica set
# > kubectl create -f <yaml file>

```

## service

```bash

# get the list of services
> kubectl get services

# create a new service
# > kubectl create -f <yaml file>

# get details of selected service
# > kubectl describe service <service name>

```
