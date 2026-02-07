package com.learning.spring.batch.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;

import jakarta.annotation.Nullable;

/**
 * Sample Job with step and tasklet with MYSQL Database
 * 
 *    Job -> Step -> Tasklet
 */
@Configuration
public class SampleJobConfig2 
{
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Bean
    Job secondJob(JobRepository jobRepository, PlatformTransactionManager transactionManager)
	{
		return new JobBuilder("secondJob", jobRepository)
					.incrementer(new RunIdIncrementer())
					.start(secondStep(jobRepository, transactionManager))
					.build();
					
	}
	
    Step secondStep(JobRepository jobRepository, PlatformTransactionManager transactionManager)
	{
		return new StepBuilder("secondStep", jobRepository)
				      .tasklet(mysqlDbTasklet(), transactionManager)
				      .build();
	}
	
	Tasklet mysqlDbTasklet()
	{
		return new Tasklet() {
			
			@Override
			public @Nullable RepeatStatus execute(StepContribution contribution, ChunkContext chunkContext) throws Exception {
				
				String sql = "SELECT COUNT(*) FROM emp.employee";
				
				Long empCount = jdbcTemplate.queryForObject(sql, Long.class);
				
				System.out.println("Count of Employees : "+empCount);
				
				return RepeatStatus.FINISHED;
			}
		};
	}
	
	
}
