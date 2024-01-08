mvn clean install &&  cd target && ren sofy.jar sofy_docker.jar && scp -r -o MACs=hmac-sha2-512 sofy_docker.jar root@talent4gig.artera.farm:/home/talent4gig/sofy/backend && ssh -m hmac-sha2-512 root@talent4gig.artera.farm "systemctl restart sofy_docker.service && journalctl -u sofy_docker.service -f" 

