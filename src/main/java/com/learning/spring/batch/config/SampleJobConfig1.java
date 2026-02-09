package com.learning.spring.batch.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import com.learning.spring.batch.tasklet.SecondTasklet;

import jakarta.annotation.Nullable;

/**
 * Sample Job with step and tasklet with H2 Database
 * 
 *    Job -> Step -> Tasklet
 */
@Configuration
public class SampleJobConfig1 
{
	private static final Logger logger =  LoggerFactory.getLogger(SampleJobConfig1.class);
	
	@Bean
    Job firstJob(JobRepository jobRepository, PlatformTransactionManager transactionManager)
	{
		return new JobBuilder("firstJob", jobRepository)
					.start(firstStep(jobRepository, transactionManager))
					.next(secondStep(jobRepository, null, null))
					.build();
					
	}
	
    Step firstStep(JobRepository jobRepository, PlatformTransactionManager transactionManager)
	{
		return new StepBuilder("firstStep", jobRepository)
				      .tasklet(firstTasklet(), transactionManager)
				      .build();
	}
	
	Tasklet firstTasklet()
	{
		return new Tasklet() {
			
			@Override
			public @Nullable RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
				
				logger.info("First Tasklet Completed..");
				return RepeatStatus.FINISHED;
			}
		};
	}
	
	@Bean //## Defined as Bean so that the Externally implemented SecondTasklet can be injected 
	Step secondStep(JobRepository jobRepository, PlatformTransactionManager transactionManager, SecondTasklet secondTasklet)
	{
		return new StepBuilder("secondStep", jobRepository)
				      .tasklet(secondTasklet, transactionManager)
				      .build();
	}
	
}
