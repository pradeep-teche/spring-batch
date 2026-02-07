package com.learning.spring.batch.main;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.learning.spring.batch.Dispatcher;

@Component("sampleJob2Launcher")
public class SampleJob2Launcher implements Dispatcher
{
	
	@Autowired
	JobLauncher jobLauncher;
    
	@Autowired
	Job secondJob;
	 
	public void run(String... args) throws Exception 
	{
		JobParameters jobParameters = new JobParametersBuilder()
                .addLong("run.id", System.currentTimeMillis())
                .toJobParameters();

        jobLauncher.run(secondJob, jobParameters);
		
	}
	
}
