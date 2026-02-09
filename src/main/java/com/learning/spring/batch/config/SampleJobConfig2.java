package com.learning.spring.batch.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

import com.learning.spring.batch.jpa.EmployeeRepository;

import jakarta.annotation.Nullable;

/**
 * Sample Job with step and tasklet with MYSQL Database
 * 
 *    Job -> Step -> Tasklet
 */
@Configuration
public class SampleJobConfig2 
{
	
	private static final Logger logger =  LoggerFactory.getLogger(SampleJobConfig2.class);

	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	EmployeeRepository empRepo;
	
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
				
				logger.info("Count of Employees [JDBC-TEMPLATE] : {}",empCount);
				logger.info("Count of Employees [JPA]           : {}",empRepo.count());
				
				return RepeatStatus.FINISHED;
			}
		};
	}
	
	
}
