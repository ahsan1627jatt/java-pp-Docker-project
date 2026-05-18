#stable base image of java runtime 
FROM eclipse-temurin:21-jdk


#Set the working directory where all operations done 
WORkDIR /app


#copy the source code from your host to container 
COPY . .


#compile the java code
RUN javac profile.java 


#Run the application when container start
CMD ["java" , "profile.java"]



