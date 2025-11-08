FROM tomcat:10.1.48-jdk21

WORKDIR /usr/local/tomcat

COPY target/number-servlet-1.0-SNAPSHOT.war webapps/ROOT.war

CMD ["catalina.sh", "run"]
